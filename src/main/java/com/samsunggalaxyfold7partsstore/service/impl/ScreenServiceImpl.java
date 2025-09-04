package com.samsunggalaxyfold7partsstore.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.service.impl.GenericServiceImpl;
import com.samsunggalaxyfold7partsstore.dao.ScreenDAO;
import com.samsunggalaxyfold7partsstore.domain.Screen;
import com.samsunggalaxyfold7partsstore.dto.ScreenDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenPageDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.ScreenService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class ScreenServiceImpl extends GenericServiceImpl<Screen, Integer> implements ScreenService {

    private final static Logger logger = LoggerFactory.getLogger(ScreenServiceImpl.class);

	@Autowired
	ScreenDAO screenDao;

	


	@Override
	public GenericDAO<Screen, Integer> getDAO() {
		return (GenericDAO<Screen, Integer>) screenDao;
	}
	
	public List<Screen> findAll () {
		List<Screen> screens = screenDao.findAll();
		
		return screens;	
		
	}

	public ResultDTO addScreen(ScreenDTO screenDTO, RequestDTO requestDTO) {

		Screen screen = new Screen();

		screen.setScreenId(screenDTO.getScreenId());


		screen.setSize(screenDTO.getSize());


		screen.setResolution(screenDTO.getResolution());


		screen.setPhoneId(screenDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		screen = screenDao.save(screen);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Screen> getAllScreens(Pageable pageable) {
		return screenDao.findAll(pageable);
	}

	public Page<Screen> getAllScreens(Specification<Screen> spec, Pageable pageable) {
		return screenDao.findAll(spec, pageable);
	}

	public ResponseEntity<ScreenPageDTO> getScreens(ScreenSearchDTO screenSearchDTO) {
	
			Integer screenId = screenSearchDTO.getScreenId(); 
 			String size = screenSearchDTO.getSize(); 
 			String resolution = screenSearchDTO.getResolution(); 
 			Integer phoneId = screenSearchDTO.getPhoneId(); 
 			String sortBy = screenSearchDTO.getSortBy();
			String sortOrder = screenSearchDTO.getSortOrder();
			String searchQuery = screenSearchDTO.getSearchQuery();
			Integer page = screenSearchDTO.getPage();
			Integer size = screenSearchDTO.getSize();

	        Specification<Screen> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, screenId, "screenId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, size, "size"); 
			
			spec = ControllerUtils.andIfNecessary(spec, resolution, "resolution"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("size")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("resolution")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Screen> screens = this.getAllScreens(spec, pageable);
		
		//System.out.println(String.valueOf(screens.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(screens.getTotalPages()));
		
		List<Screen> screensList = screens.getContent();
		
		ScreenConvertCriteriaDTO convertCriteria = new ScreenConvertCriteriaDTO();
		List<ScreenDTO> screenDTOs = this.convertScreensToScreenDTOs(screensList,convertCriteria);
		
		ScreenPageDTO screenPageDTO = new ScreenPageDTO();
		screenPageDTO.setScreens(screenDTOs);
		screenPageDTO.setTotalElements(screens.getTotalElements());
		return ResponseEntity.ok(screenPageDTO);
	}

	public List<ScreenDTO> convertScreensToScreenDTOs(List<Screen> screens, ScreenConvertCriteriaDTO convertCriteria) {
		
		List<ScreenDTO> screenDTOs = new ArrayList<ScreenDTO>();
		
		for (Screen screen : screens) {
			screenDTOs.add(convertScreenToScreenDTO(screen,convertCriteria));
		}
		
		return screenDTOs;

	}
	
	public ScreenDTO convertScreenToScreenDTO(Screen screen, ScreenConvertCriteriaDTO convertCriteria) {
		
		ScreenDTO screenDTO = new ScreenDTO();
		
		screenDTO.setScreenId(screen.getScreenId());

	
		screenDTO.setSize(screen.getSize());

	
		screenDTO.setResolution(screen.getResolution());

	
		screenDTO.setPhoneId(screen.getPhoneId());

	

		
		return screenDTO;
	}

	public ResultDTO updateScreen(ScreenDTO screenDTO, RequestDTO requestDTO) {
		
		Screen screen = screenDao.getById(screenDTO.getScreenId());

		screen.setScreenId(ControllerUtils.setValue(screen.getScreenId(), screenDTO.getScreenId()));

		screen.setSize(ControllerUtils.setValue(screen.getSize(), screenDTO.getSize()));

		screen.setResolution(ControllerUtils.setValue(screen.getResolution(), screenDTO.getResolution()));

		screen.setPhoneId(ControllerUtils.setValue(screen.getPhoneId(), screenDTO.getPhoneId()));



        screen = screenDao.save(screen);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ScreenDTO getScreenDTOById(Integer screenId) {
	
		Screen screen = screenDao.getById(screenId);
			
		
		ScreenConvertCriteriaDTO convertCriteria = new ScreenConvertCriteriaDTO();
		return(this.convertScreenToScreenDTO(screen,convertCriteria));
	}







}

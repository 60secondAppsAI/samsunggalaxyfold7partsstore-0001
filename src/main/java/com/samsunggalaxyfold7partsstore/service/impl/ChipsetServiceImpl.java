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
import com.samsunggalaxyfold7partsstore.dao.ChipsetDAO;
import com.samsunggalaxyfold7partsstore.domain.Chipset;
import com.samsunggalaxyfold7partsstore.dto.ChipsetDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetPageDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.ChipsetService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class ChipsetServiceImpl extends GenericServiceImpl<Chipset, Integer> implements ChipsetService {

    private final static Logger logger = LoggerFactory.getLogger(ChipsetServiceImpl.class);

	@Autowired
	ChipsetDAO chipsetDao;

	


	@Override
	public GenericDAO<Chipset, Integer> getDAO() {
		return (GenericDAO<Chipset, Integer>) chipsetDao;
	}
	
	public List<Chipset> findAll () {
		List<Chipset> chipsets = chipsetDao.findAll();
		
		return chipsets;	
		
	}

	public ResultDTO addChipset(ChipsetDTO chipsetDTO, RequestDTO requestDTO) {

		Chipset chipset = new Chipset();

		chipset.setChipsetId(chipsetDTO.getChipsetId());


		chipset.setModel(chipsetDTO.getModel());


		chipset.setManufacturer(chipsetDTO.getManufacturer());


		chipset.setPhoneId(chipsetDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		chipset = chipsetDao.save(chipset);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Chipset> getAllChipsets(Pageable pageable) {
		return chipsetDao.findAll(pageable);
	}

	public Page<Chipset> getAllChipsets(Specification<Chipset> spec, Pageable pageable) {
		return chipsetDao.findAll(spec, pageable);
	}

	public ResponseEntity<ChipsetPageDTO> getChipsets(ChipsetSearchDTO chipsetSearchDTO) {
	
			Integer chipsetId = chipsetSearchDTO.getChipsetId(); 
 			String model = chipsetSearchDTO.getModel(); 
 			String manufacturer = chipsetSearchDTO.getManufacturer(); 
 			Integer phoneId = chipsetSearchDTO.getPhoneId(); 
 			String sortBy = chipsetSearchDTO.getSortBy();
			String sortOrder = chipsetSearchDTO.getSortOrder();
			String searchQuery = chipsetSearchDTO.getSearchQuery();
			Integer page = chipsetSearchDTO.getPage();
			Integer size = chipsetSearchDTO.getSize();

	        Specification<Chipset> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, chipsetId, "chipsetId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, model, "model"); 
			
			spec = ControllerUtils.andIfNecessary(spec, manufacturer, "manufacturer"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("model")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("manufacturer")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Chipset> chipsets = this.getAllChipsets(spec, pageable);
		
		//System.out.println(String.valueOf(chipsets.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(chipsets.getTotalPages()));
		
		List<Chipset> chipsetsList = chipsets.getContent();
		
		ChipsetConvertCriteriaDTO convertCriteria = new ChipsetConvertCriteriaDTO();
		List<ChipsetDTO> chipsetDTOs = this.convertChipsetsToChipsetDTOs(chipsetsList,convertCriteria);
		
		ChipsetPageDTO chipsetPageDTO = new ChipsetPageDTO();
		chipsetPageDTO.setChipsets(chipsetDTOs);
		chipsetPageDTO.setTotalElements(chipsets.getTotalElements());
		return ResponseEntity.ok(chipsetPageDTO);
	}

	public List<ChipsetDTO> convertChipsetsToChipsetDTOs(List<Chipset> chipsets, ChipsetConvertCriteriaDTO convertCriteria) {
		
		List<ChipsetDTO> chipsetDTOs = new ArrayList<ChipsetDTO>();
		
		for (Chipset chipset : chipsets) {
			chipsetDTOs.add(convertChipsetToChipsetDTO(chipset,convertCriteria));
		}
		
		return chipsetDTOs;

	}
	
	public ChipsetDTO convertChipsetToChipsetDTO(Chipset chipset, ChipsetConvertCriteriaDTO convertCriteria) {
		
		ChipsetDTO chipsetDTO = new ChipsetDTO();
		
		chipsetDTO.setChipsetId(chipset.getChipsetId());

	
		chipsetDTO.setModel(chipset.getModel());

	
		chipsetDTO.setManufacturer(chipset.getManufacturer());

	
		chipsetDTO.setPhoneId(chipset.getPhoneId());

	

		
		return chipsetDTO;
	}

	public ResultDTO updateChipset(ChipsetDTO chipsetDTO, RequestDTO requestDTO) {
		
		Chipset chipset = chipsetDao.getById(chipsetDTO.getChipsetId());

		chipset.setChipsetId(ControllerUtils.setValue(chipset.getChipsetId(), chipsetDTO.getChipsetId()));

		chipset.setModel(ControllerUtils.setValue(chipset.getModel(), chipsetDTO.getModel()));

		chipset.setManufacturer(ControllerUtils.setValue(chipset.getManufacturer(), chipsetDTO.getManufacturer()));

		chipset.setPhoneId(ControllerUtils.setValue(chipset.getPhoneId(), chipsetDTO.getPhoneId()));



        chipset = chipsetDao.save(chipset);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ChipsetDTO getChipsetDTOById(Integer chipsetId) {
	
		Chipset chipset = chipsetDao.getById(chipsetId);
			
		
		ChipsetConvertCriteriaDTO convertCriteria = new ChipsetConvertCriteriaDTO();
		return(this.convertChipsetToChipsetDTO(chipset,convertCriteria));
	}







}

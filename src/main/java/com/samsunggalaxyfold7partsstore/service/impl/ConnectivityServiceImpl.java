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
import com.samsunggalaxyfold7partsstore.dao.ConnectivityDAO;
import com.samsunggalaxyfold7partsstore.domain.Connectivity;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivitySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityPageDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.ConnectivityService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class ConnectivityServiceImpl extends GenericServiceImpl<Connectivity, Integer> implements ConnectivityService {

    private final static Logger logger = LoggerFactory.getLogger(ConnectivityServiceImpl.class);

	@Autowired
	ConnectivityDAO connectivityDao;

	


	@Override
	public GenericDAO<Connectivity, Integer> getDAO() {
		return (GenericDAO<Connectivity, Integer>) connectivityDao;
	}
	
	public List<Connectivity> findAll () {
		List<Connectivity> connectivitys = connectivityDao.findAll();
		
		return connectivitys;	
		
	}

	public ResultDTO addConnectivity(ConnectivityDTO connectivityDTO, RequestDTO requestDTO) {

		Connectivity connectivity = new Connectivity();

		connectivity.setConnectivityId(connectivityDTO.getConnectivityId());


		connectivity.setType(connectivityDTO.getType());


		connectivity.setPhoneId(connectivityDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		connectivity = connectivityDao.save(connectivity);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Connectivity> getAllConnectivitys(Pageable pageable) {
		return connectivityDao.findAll(pageable);
	}

	public Page<Connectivity> getAllConnectivitys(Specification<Connectivity> spec, Pageable pageable) {
		return connectivityDao.findAll(spec, pageable);
	}

	public ResponseEntity<ConnectivityPageDTO> getConnectivitys(ConnectivitySearchDTO connectivitySearchDTO) {
	
			Integer connectivityId = connectivitySearchDTO.getConnectivityId(); 
 			String type = connectivitySearchDTO.getType(); 
 			Integer phoneId = connectivitySearchDTO.getPhoneId(); 
 			String sortBy = connectivitySearchDTO.getSortBy();
			String sortOrder = connectivitySearchDTO.getSortOrder();
			String searchQuery = connectivitySearchDTO.getSearchQuery();
			Integer page = connectivitySearchDTO.getPage();
			Integer size = connectivitySearchDTO.getSize();

	        Specification<Connectivity> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, connectivityId, "connectivityId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, type, "type"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("type")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Connectivity> connectivitys = this.getAllConnectivitys(spec, pageable);
		
		//System.out.println(String.valueOf(connectivitys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(connectivitys.getTotalPages()));
		
		List<Connectivity> connectivitysList = connectivitys.getContent();
		
		ConnectivityConvertCriteriaDTO convertCriteria = new ConnectivityConvertCriteriaDTO();
		List<ConnectivityDTO> connectivityDTOs = this.convertConnectivitysToConnectivityDTOs(connectivitysList,convertCriteria);
		
		ConnectivityPageDTO connectivityPageDTO = new ConnectivityPageDTO();
		connectivityPageDTO.setConnectivitys(connectivityDTOs);
		connectivityPageDTO.setTotalElements(connectivitys.getTotalElements());
		return ResponseEntity.ok(connectivityPageDTO);
	}

	public List<ConnectivityDTO> convertConnectivitysToConnectivityDTOs(List<Connectivity> connectivitys, ConnectivityConvertCriteriaDTO convertCriteria) {
		
		List<ConnectivityDTO> connectivityDTOs = new ArrayList<ConnectivityDTO>();
		
		for (Connectivity connectivity : connectivitys) {
			connectivityDTOs.add(convertConnectivityToConnectivityDTO(connectivity,convertCriteria));
		}
		
		return connectivityDTOs;

	}
	
	public ConnectivityDTO convertConnectivityToConnectivityDTO(Connectivity connectivity, ConnectivityConvertCriteriaDTO convertCriteria) {
		
		ConnectivityDTO connectivityDTO = new ConnectivityDTO();
		
		connectivityDTO.setConnectivityId(connectivity.getConnectivityId());

	
		connectivityDTO.setType(connectivity.getType());

	
		connectivityDTO.setPhoneId(connectivity.getPhoneId());

	

		
		return connectivityDTO;
	}

	public ResultDTO updateConnectivity(ConnectivityDTO connectivityDTO, RequestDTO requestDTO) {
		
		Connectivity connectivity = connectivityDao.getById(connectivityDTO.getConnectivityId());

		connectivity.setConnectivityId(ControllerUtils.setValue(connectivity.getConnectivityId(), connectivityDTO.getConnectivityId()));

		connectivity.setType(ControllerUtils.setValue(connectivity.getType(), connectivityDTO.getType()));

		connectivity.setPhoneId(ControllerUtils.setValue(connectivity.getPhoneId(), connectivityDTO.getPhoneId()));



        connectivity = connectivityDao.save(connectivity);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ConnectivityDTO getConnectivityDTOById(Integer connectivityId) {
	
		Connectivity connectivity = connectivityDao.getById(connectivityId);
			
		
		ConnectivityConvertCriteriaDTO convertCriteria = new ConnectivityConvertCriteriaDTO();
		return(this.convertConnectivityToConnectivityDTO(connectivity,convertCriteria));
	}







}

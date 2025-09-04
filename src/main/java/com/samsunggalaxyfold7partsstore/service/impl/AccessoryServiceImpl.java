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
import com.samsunggalaxyfold7partsstore.dao.AccessoryDAO;
import com.samsunggalaxyfold7partsstore.domain.Accessory;
import com.samsunggalaxyfold7partsstore.dto.AccessoryDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessorySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessoryPageDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessoryConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.AccessoryService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class AccessoryServiceImpl extends GenericServiceImpl<Accessory, Integer> implements AccessoryService {

    private final static Logger logger = LoggerFactory.getLogger(AccessoryServiceImpl.class);

	@Autowired
	AccessoryDAO accessoryDao;

	


	@Override
	public GenericDAO<Accessory, Integer> getDAO() {
		return (GenericDAO<Accessory, Integer>) accessoryDao;
	}
	
	public List<Accessory> findAll () {
		List<Accessory> accessorys = accessoryDao.findAll();
		
		return accessorys;	
		
	}

	public ResultDTO addAccessory(AccessoryDTO accessoryDTO, RequestDTO requestDTO) {

		Accessory accessory = new Accessory();

		accessory.setAccessoryId(accessoryDTO.getAccessoryId());


		accessory.setName(accessoryDTO.getName());


		accessory.setCompatiblePhone(accessoryDTO.getCompatiblePhone());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		accessory = accessoryDao.save(accessory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Accessory> getAllAccessorys(Pageable pageable) {
		return accessoryDao.findAll(pageable);
	}

	public Page<Accessory> getAllAccessorys(Specification<Accessory> spec, Pageable pageable) {
		return accessoryDao.findAll(spec, pageable);
	}

	public ResponseEntity<AccessoryPageDTO> getAccessorys(AccessorySearchDTO accessorySearchDTO) {
	
			Integer accessoryId = accessorySearchDTO.getAccessoryId(); 
 			String name = accessorySearchDTO.getName(); 
 			String compatiblePhone = accessorySearchDTO.getCompatiblePhone(); 
 			String sortBy = accessorySearchDTO.getSortBy();
			String sortOrder = accessorySearchDTO.getSortOrder();
			String searchQuery = accessorySearchDTO.getSearchQuery();
			Integer page = accessorySearchDTO.getPage();
			Integer size = accessorySearchDTO.getSize();

	        Specification<Accessory> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, accessoryId, "accessoryId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, compatiblePhone, "compatiblePhone"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("compatiblePhone")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Accessory> accessorys = this.getAllAccessorys(spec, pageable);
		
		//System.out.println(String.valueOf(accessorys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(accessorys.getTotalPages()));
		
		List<Accessory> accessorysList = accessorys.getContent();
		
		AccessoryConvertCriteriaDTO convertCriteria = new AccessoryConvertCriteriaDTO();
		List<AccessoryDTO> accessoryDTOs = this.convertAccessorysToAccessoryDTOs(accessorysList,convertCriteria);
		
		AccessoryPageDTO accessoryPageDTO = new AccessoryPageDTO();
		accessoryPageDTO.setAccessorys(accessoryDTOs);
		accessoryPageDTO.setTotalElements(accessorys.getTotalElements());
		return ResponseEntity.ok(accessoryPageDTO);
	}

	public List<AccessoryDTO> convertAccessorysToAccessoryDTOs(List<Accessory> accessorys, AccessoryConvertCriteriaDTO convertCriteria) {
		
		List<AccessoryDTO> accessoryDTOs = new ArrayList<AccessoryDTO>();
		
		for (Accessory accessory : accessorys) {
			accessoryDTOs.add(convertAccessoryToAccessoryDTO(accessory,convertCriteria));
		}
		
		return accessoryDTOs;

	}
	
	public AccessoryDTO convertAccessoryToAccessoryDTO(Accessory accessory, AccessoryConvertCriteriaDTO convertCriteria) {
		
		AccessoryDTO accessoryDTO = new AccessoryDTO();
		
		accessoryDTO.setAccessoryId(accessory.getAccessoryId());

	
		accessoryDTO.setName(accessory.getName());

	
		accessoryDTO.setCompatiblePhone(accessory.getCompatiblePhone());

	

		
		return accessoryDTO;
	}

	public ResultDTO updateAccessory(AccessoryDTO accessoryDTO, RequestDTO requestDTO) {
		
		Accessory accessory = accessoryDao.getById(accessoryDTO.getAccessoryId());

		accessory.setAccessoryId(ControllerUtils.setValue(accessory.getAccessoryId(), accessoryDTO.getAccessoryId()));

		accessory.setName(ControllerUtils.setValue(accessory.getName(), accessoryDTO.getName()));

		accessory.setCompatiblePhone(ControllerUtils.setValue(accessory.getCompatiblePhone(), accessoryDTO.getCompatiblePhone()));



        accessory = accessoryDao.save(accessory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AccessoryDTO getAccessoryDTOById(Integer accessoryId) {
	
		Accessory accessory = accessoryDao.getById(accessoryId);
			
		
		AccessoryConvertCriteriaDTO convertCriteria = new AccessoryConvertCriteriaDTO();
		return(this.convertAccessoryToAccessoryDTO(accessory,convertCriteria));
	}







}

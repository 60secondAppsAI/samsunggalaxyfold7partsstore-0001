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
import com.samsunggalaxyfold7partsstore.dao.OperatingSystemDAO;
import com.samsunggalaxyfold7partsstore.domain.OperatingSystem;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemPageDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.OperatingSystemService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class OperatingSystemServiceImpl extends GenericServiceImpl<OperatingSystem, Integer> implements OperatingSystemService {

    private final static Logger logger = LoggerFactory.getLogger(OperatingSystemServiceImpl.class);

	@Autowired
	OperatingSystemDAO operatingSystemDao;

	


	@Override
	public GenericDAO<OperatingSystem, Integer> getDAO() {
		return (GenericDAO<OperatingSystem, Integer>) operatingSystemDao;
	}
	
	public List<OperatingSystem> findAll () {
		List<OperatingSystem> operatingSystems = operatingSystemDao.findAll();
		
		return operatingSystems;	
		
	}

	public ResultDTO addOperatingSystem(OperatingSystemDTO operatingSystemDTO, RequestDTO requestDTO) {

		OperatingSystem operatingSystem = new OperatingSystem();

		operatingSystem.setOperatingSystemId(operatingSystemDTO.getOperatingSystemId());


		operatingSystem.setName(operatingSystemDTO.getName());


		operatingSystem.setVersion(operatingSystemDTO.getVersion());


		operatingSystem.setPhoneId(operatingSystemDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		operatingSystem = operatingSystemDao.save(operatingSystem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<OperatingSystem> getAllOperatingSystems(Pageable pageable) {
		return operatingSystemDao.findAll(pageable);
	}

	public Page<OperatingSystem> getAllOperatingSystems(Specification<OperatingSystem> spec, Pageable pageable) {
		return operatingSystemDao.findAll(spec, pageable);
	}

	public ResponseEntity<OperatingSystemPageDTO> getOperatingSystems(OperatingSystemSearchDTO operatingSystemSearchDTO) {
	
			Integer operatingSystemId = operatingSystemSearchDTO.getOperatingSystemId(); 
 			String name = operatingSystemSearchDTO.getName(); 
 			String version = operatingSystemSearchDTO.getVersion(); 
 			Integer phoneId = operatingSystemSearchDTO.getPhoneId(); 
 			String sortBy = operatingSystemSearchDTO.getSortBy();
			String sortOrder = operatingSystemSearchDTO.getSortOrder();
			String searchQuery = operatingSystemSearchDTO.getSearchQuery();
			Integer page = operatingSystemSearchDTO.getPage();
			Integer size = operatingSystemSearchDTO.getSize();

	        Specification<OperatingSystem> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, operatingSystemId, "operatingSystemId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, version, "version"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("version")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<OperatingSystem> operatingSystems = this.getAllOperatingSystems(spec, pageable);
		
		//System.out.println(String.valueOf(operatingSystems.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(operatingSystems.getTotalPages()));
		
		List<OperatingSystem> operatingSystemsList = operatingSystems.getContent();
		
		OperatingSystemConvertCriteriaDTO convertCriteria = new OperatingSystemConvertCriteriaDTO();
		List<OperatingSystemDTO> operatingSystemDTOs = this.convertOperatingSystemsToOperatingSystemDTOs(operatingSystemsList,convertCriteria);
		
		OperatingSystemPageDTO operatingSystemPageDTO = new OperatingSystemPageDTO();
		operatingSystemPageDTO.setOperatingSystems(operatingSystemDTOs);
		operatingSystemPageDTO.setTotalElements(operatingSystems.getTotalElements());
		return ResponseEntity.ok(operatingSystemPageDTO);
	}

	public List<OperatingSystemDTO> convertOperatingSystemsToOperatingSystemDTOs(List<OperatingSystem> operatingSystems, OperatingSystemConvertCriteriaDTO convertCriteria) {
		
		List<OperatingSystemDTO> operatingSystemDTOs = new ArrayList<OperatingSystemDTO>();
		
		for (OperatingSystem operatingSystem : operatingSystems) {
			operatingSystemDTOs.add(convertOperatingSystemToOperatingSystemDTO(operatingSystem,convertCriteria));
		}
		
		return operatingSystemDTOs;

	}
	
	public OperatingSystemDTO convertOperatingSystemToOperatingSystemDTO(OperatingSystem operatingSystem, OperatingSystemConvertCriteriaDTO convertCriteria) {
		
		OperatingSystemDTO operatingSystemDTO = new OperatingSystemDTO();
		
		operatingSystemDTO.setOperatingSystemId(operatingSystem.getOperatingSystemId());

	
		operatingSystemDTO.setName(operatingSystem.getName());

	
		operatingSystemDTO.setVersion(operatingSystem.getVersion());

	
		operatingSystemDTO.setPhoneId(operatingSystem.getPhoneId());

	

		
		return operatingSystemDTO;
	}

	public ResultDTO updateOperatingSystem(OperatingSystemDTO operatingSystemDTO, RequestDTO requestDTO) {
		
		OperatingSystem operatingSystem = operatingSystemDao.getById(operatingSystemDTO.getOperatingSystemId());

		operatingSystem.setOperatingSystemId(ControllerUtils.setValue(operatingSystem.getOperatingSystemId(), operatingSystemDTO.getOperatingSystemId()));

		operatingSystem.setName(ControllerUtils.setValue(operatingSystem.getName(), operatingSystemDTO.getName()));

		operatingSystem.setVersion(ControllerUtils.setValue(operatingSystem.getVersion(), operatingSystemDTO.getVersion()));

		operatingSystem.setPhoneId(ControllerUtils.setValue(operatingSystem.getPhoneId(), operatingSystemDTO.getPhoneId()));



        operatingSystem = operatingSystemDao.save(operatingSystem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public OperatingSystemDTO getOperatingSystemDTOById(Integer operatingSystemId) {
	
		OperatingSystem operatingSystem = operatingSystemDao.getById(operatingSystemId);
			
		
		OperatingSystemConvertCriteriaDTO convertCriteria = new OperatingSystemConvertCriteriaDTO();
		return(this.convertOperatingSystemToOperatingSystemDTO(operatingSystem,convertCriteria));
	}







}

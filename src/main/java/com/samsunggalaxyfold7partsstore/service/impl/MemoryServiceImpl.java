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
import com.samsunggalaxyfold7partsstore.dao.MemoryDAO;
import com.samsunggalaxyfold7partsstore.domain.Memory;
import com.samsunggalaxyfold7partsstore.dto.MemoryDTO;
import com.samsunggalaxyfold7partsstore.dto.MemorySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.MemoryPageDTO;
import com.samsunggalaxyfold7partsstore.dto.MemoryConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.MemoryService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class MemoryServiceImpl extends GenericServiceImpl<Memory, Integer> implements MemoryService {

    private final static Logger logger = LoggerFactory.getLogger(MemoryServiceImpl.class);

	@Autowired
	MemoryDAO memoryDao;

	


	@Override
	public GenericDAO<Memory, Integer> getDAO() {
		return (GenericDAO<Memory, Integer>) memoryDao;
	}
	
	public List<Memory> findAll () {
		List<Memory> memorys = memoryDao.findAll();
		
		return memorys;	
		
	}

	public ResultDTO addMemory(MemoryDTO memoryDTO, RequestDTO requestDTO) {

		Memory memory = new Memory();

		memory.setMemoryId(memoryDTO.getMemoryId());


		memory.setType(memoryDTO.getType());


		memory.setSize(memoryDTO.getSize());


		memory.setPhoneId(memoryDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		memory = memoryDao.save(memory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Memory> getAllMemorys(Pageable pageable) {
		return memoryDao.findAll(pageable);
	}

	public Page<Memory> getAllMemorys(Specification<Memory> spec, Pageable pageable) {
		return memoryDao.findAll(spec, pageable);
	}

	public ResponseEntity<MemoryPageDTO> getMemorys(MemorySearchDTO memorySearchDTO) {
	
			Integer memoryId = memorySearchDTO.getMemoryId(); 
 			String type = memorySearchDTO.getType(); 
  			Integer phoneId = memorySearchDTO.getPhoneId(); 
 			String sortBy = memorySearchDTO.getSortBy();
			String sortOrder = memorySearchDTO.getSortOrder();
			String searchQuery = memorySearchDTO.getSearchQuery();
			Integer page = memorySearchDTO.getPage();
			Integer size = memorySearchDTO.getSize();

	        Specification<Memory> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, memoryId, "memoryId"); 
			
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

		Page<Memory> memorys = this.getAllMemorys(spec, pageable);
		
		//System.out.println(String.valueOf(memorys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(memorys.getTotalPages()));
		
		List<Memory> memorysList = memorys.getContent();
		
		MemoryConvertCriteriaDTO convertCriteria = new MemoryConvertCriteriaDTO();
		List<MemoryDTO> memoryDTOs = this.convertMemorysToMemoryDTOs(memorysList,convertCriteria);
		
		MemoryPageDTO memoryPageDTO = new MemoryPageDTO();
		memoryPageDTO.setMemorys(memoryDTOs);
		memoryPageDTO.setTotalElements(memorys.getTotalElements());
		return ResponseEntity.ok(memoryPageDTO);
	}

	public List<MemoryDTO> convertMemorysToMemoryDTOs(List<Memory> memorys, MemoryConvertCriteriaDTO convertCriteria) {
		
		List<MemoryDTO> memoryDTOs = new ArrayList<MemoryDTO>();
		
		for (Memory memory : memorys) {
			memoryDTOs.add(convertMemoryToMemoryDTO(memory,convertCriteria));
		}
		
		return memoryDTOs;

	}
	
	public MemoryDTO convertMemoryToMemoryDTO(Memory memory, MemoryConvertCriteriaDTO convertCriteria) {
		
		MemoryDTO memoryDTO = new MemoryDTO();
		
		memoryDTO.setMemoryId(memory.getMemoryId());

	
		memoryDTO.setType(memory.getType());

	
		memoryDTO.setSize(memory.getSize());

	
		memoryDTO.setPhoneId(memory.getPhoneId());

	

		
		return memoryDTO;
	}

	public ResultDTO updateMemory(MemoryDTO memoryDTO, RequestDTO requestDTO) {
		
		Memory memory = memoryDao.getById(memoryDTO.getMemoryId());

		memory.setMemoryId(ControllerUtils.setValue(memory.getMemoryId(), memoryDTO.getMemoryId()));

		memory.setType(ControllerUtils.setValue(memory.getType(), memoryDTO.getType()));

		memory.setSize(ControllerUtils.setValue(memory.getSize(), memoryDTO.getSize()));

		memory.setPhoneId(ControllerUtils.setValue(memory.getPhoneId(), memoryDTO.getPhoneId()));



        memory = memoryDao.save(memory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MemoryDTO getMemoryDTOById(Integer memoryId) {
	
		Memory memory = memoryDao.getById(memoryId);
			
		
		MemoryConvertCriteriaDTO convertCriteria = new MemoryConvertCriteriaDTO();
		return(this.convertMemoryToMemoryDTO(memory,convertCriteria));
	}







}

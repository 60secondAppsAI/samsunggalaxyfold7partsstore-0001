package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Memory;
import com.samsunggalaxyfold7partsstore.dto.MemoryDTO;
import com.samsunggalaxyfold7partsstore.dto.MemorySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.MemoryPageDTO;
import com.samsunggalaxyfold7partsstore.dto.MemoryConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MemoryService extends GenericService<Memory, Integer> {

	List<Memory> findAll();

	ResultDTO addMemory(MemoryDTO memoryDTO, RequestDTO requestDTO);

	ResultDTO updateMemory(MemoryDTO memoryDTO, RequestDTO requestDTO);

    Page<Memory> getAllMemorys(Pageable pageable);

    Page<Memory> getAllMemorys(Specification<Memory> spec, Pageable pageable);

	ResponseEntity<MemoryPageDTO> getMemorys(MemorySearchDTO memorySearchDTO);
	
	List<MemoryDTO> convertMemorysToMemoryDTOs(List<Memory> memorys, MemoryConvertCriteriaDTO convertCriteria);

	MemoryDTO getMemoryDTOById(Integer memoryId);







}






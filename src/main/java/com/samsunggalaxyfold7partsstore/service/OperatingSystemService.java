package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.OperatingSystem;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemPageDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OperatingSystemService extends GenericService<OperatingSystem, Integer> {

	List<OperatingSystem> findAll();

	ResultDTO addOperatingSystem(OperatingSystemDTO operatingSystemDTO, RequestDTO requestDTO);

	ResultDTO updateOperatingSystem(OperatingSystemDTO operatingSystemDTO, RequestDTO requestDTO);

    Page<OperatingSystem> getAllOperatingSystems(Pageable pageable);

    Page<OperatingSystem> getAllOperatingSystems(Specification<OperatingSystem> spec, Pageable pageable);

	ResponseEntity<OperatingSystemPageDTO> getOperatingSystems(OperatingSystemSearchDTO operatingSystemSearchDTO);
	
	List<OperatingSystemDTO> convertOperatingSystemsToOperatingSystemDTOs(List<OperatingSystem> operatingSystems, OperatingSystemConvertCriteriaDTO convertCriteria);

	OperatingSystemDTO getOperatingSystemDTOById(Integer operatingSystemId);







}






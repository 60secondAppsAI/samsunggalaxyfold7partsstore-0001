package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Warranty;
import com.samsunggalaxyfold7partsstore.dto.WarrantyDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantyPageDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantyConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WarrantyService extends GenericService<Warranty, Integer> {

	List<Warranty> findAll();

	ResultDTO addWarranty(WarrantyDTO warrantyDTO, RequestDTO requestDTO);

	ResultDTO updateWarranty(WarrantyDTO warrantyDTO, RequestDTO requestDTO);

    Page<Warranty> getAllWarrantys(Pageable pageable);

    Page<Warranty> getAllWarrantys(Specification<Warranty> spec, Pageable pageable);

	ResponseEntity<WarrantyPageDTO> getWarrantys(WarrantySearchDTO warrantySearchDTO);
	
	List<WarrantyDTO> convertWarrantysToWarrantyDTOs(List<Warranty> warrantys, WarrantyConvertCriteriaDTO convertCriteria);

	WarrantyDTO getWarrantyDTOById(Integer warrantyId);







}






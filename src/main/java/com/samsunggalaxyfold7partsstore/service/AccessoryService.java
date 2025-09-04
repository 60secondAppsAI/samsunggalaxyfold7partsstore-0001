package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Accessory;
import com.samsunggalaxyfold7partsstore.dto.AccessoryDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessorySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessoryPageDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessoryConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccessoryService extends GenericService<Accessory, Integer> {

	List<Accessory> findAll();

	ResultDTO addAccessory(AccessoryDTO accessoryDTO, RequestDTO requestDTO);

	ResultDTO updateAccessory(AccessoryDTO accessoryDTO, RequestDTO requestDTO);

    Page<Accessory> getAllAccessorys(Pageable pageable);

    Page<Accessory> getAllAccessorys(Specification<Accessory> spec, Pageable pageable);

	ResponseEntity<AccessoryPageDTO> getAccessorys(AccessorySearchDTO accessorySearchDTO);
	
	List<AccessoryDTO> convertAccessorysToAccessoryDTOs(List<Accessory> accessorys, AccessoryConvertCriteriaDTO convertCriteria);

	AccessoryDTO getAccessoryDTOById(Integer accessoryId);







}






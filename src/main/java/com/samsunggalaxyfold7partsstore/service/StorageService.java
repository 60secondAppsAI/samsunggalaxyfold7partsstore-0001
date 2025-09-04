package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Storage;
import com.samsunggalaxyfold7partsstore.dto.StorageDTO;
import com.samsunggalaxyfold7partsstore.dto.StorageSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.StoragePageDTO;
import com.samsunggalaxyfold7partsstore.dto.StorageConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StorageService extends GenericService<Storage, Integer> {

	List<Storage> findAll();

	ResultDTO addStorage(StorageDTO storageDTO, RequestDTO requestDTO);

	ResultDTO updateStorage(StorageDTO storageDTO, RequestDTO requestDTO);

    Page<Storage> getAllStorages(Pageable pageable);

    Page<Storage> getAllStorages(Specification<Storage> spec, Pageable pageable);

	ResponseEntity<StoragePageDTO> getStorages(StorageSearchDTO storageSearchDTO);
	
	List<StorageDTO> convertStoragesToStorageDTOs(List<Storage> storages, StorageConvertCriteriaDTO convertCriteria);

	StorageDTO getStorageDTOById(Integer storageId);







}






package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Chipset;
import com.samsunggalaxyfold7partsstore.dto.ChipsetDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetPageDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ChipsetService extends GenericService<Chipset, Integer> {

	List<Chipset> findAll();

	ResultDTO addChipset(ChipsetDTO chipsetDTO, RequestDTO requestDTO);

	ResultDTO updateChipset(ChipsetDTO chipsetDTO, RequestDTO requestDTO);

    Page<Chipset> getAllChipsets(Pageable pageable);

    Page<Chipset> getAllChipsets(Specification<Chipset> spec, Pageable pageable);

	ResponseEntity<ChipsetPageDTO> getChipsets(ChipsetSearchDTO chipsetSearchDTO);
	
	List<ChipsetDTO> convertChipsetsToChipsetDTOs(List<Chipset> chipsets, ChipsetConvertCriteriaDTO convertCriteria);

	ChipsetDTO getChipsetDTOById(Integer chipsetId);







}






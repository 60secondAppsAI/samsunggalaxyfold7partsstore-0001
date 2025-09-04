package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Repair;
import com.samsunggalaxyfold7partsstore.dto.RepairDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairPageDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface RepairService extends GenericService<Repair, Integer> {

	List<Repair> findAll();

	ResultDTO addRepair(RepairDTO repairDTO, RequestDTO requestDTO);

	ResultDTO updateRepair(RepairDTO repairDTO, RequestDTO requestDTO);

    Page<Repair> getAllRepairs(Pageable pageable);

    Page<Repair> getAllRepairs(Specification<Repair> spec, Pageable pageable);

	ResponseEntity<RepairPageDTO> getRepairs(RepairSearchDTO repairSearchDTO);
	
	List<RepairDTO> convertRepairsToRepairDTOs(List<Repair> repairs, RepairConvertCriteriaDTO convertCriteria);

	RepairDTO getRepairDTOById(Integer repairId);







}






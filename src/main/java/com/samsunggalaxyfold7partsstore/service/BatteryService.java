package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Battery;
import com.samsunggalaxyfold7partsstore.dto.BatteryDTO;
import com.samsunggalaxyfold7partsstore.dto.BatterySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.BatteryPageDTO;
import com.samsunggalaxyfold7partsstore.dto.BatteryConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BatteryService extends GenericService<Battery, Integer> {

	List<Battery> findAll();

	ResultDTO addBattery(BatteryDTO batteryDTO, RequestDTO requestDTO);

	ResultDTO updateBattery(BatteryDTO batteryDTO, RequestDTO requestDTO);

    Page<Battery> getAllBatterys(Pageable pageable);

    Page<Battery> getAllBatterys(Specification<Battery> spec, Pageable pageable);

	ResponseEntity<BatteryPageDTO> getBatterys(BatterySearchDTO batterySearchDTO);
	
	List<BatteryDTO> convertBatterysToBatteryDTOs(List<Battery> batterys, BatteryConvertCriteriaDTO convertCriteria);

	BatteryDTO getBatteryDTOById(Integer batteryId);







}






package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Sensor;
import com.samsunggalaxyfold7partsstore.dto.SensorDTO;
import com.samsunggalaxyfold7partsstore.dto.SensorSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.SensorPageDTO;
import com.samsunggalaxyfold7partsstore.dto.SensorConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SensorService extends GenericService<Sensor, Integer> {

	List<Sensor> findAll();

	ResultDTO addSensor(SensorDTO sensorDTO, RequestDTO requestDTO);

	ResultDTO updateSensor(SensorDTO sensorDTO, RequestDTO requestDTO);

    Page<Sensor> getAllSensors(Pageable pageable);

    Page<Sensor> getAllSensors(Specification<Sensor> spec, Pageable pageable);

	ResponseEntity<SensorPageDTO> getSensors(SensorSearchDTO sensorSearchDTO);
	
	List<SensorDTO> convertSensorsToSensorDTOs(List<Sensor> sensors, SensorConvertCriteriaDTO convertCriteria);

	SensorDTO getSensorDTOById(Integer sensorId);







}






package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Camera;
import com.samsunggalaxyfold7partsstore.dto.CameraDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraPageDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CameraService extends GenericService<Camera, Integer> {

	List<Camera> findAll();

	ResultDTO addCamera(CameraDTO cameraDTO, RequestDTO requestDTO);

	ResultDTO updateCamera(CameraDTO cameraDTO, RequestDTO requestDTO);

    Page<Camera> getAllCameras(Pageable pageable);

    Page<Camera> getAllCameras(Specification<Camera> spec, Pageable pageable);

	ResponseEntity<CameraPageDTO> getCameras(CameraSearchDTO cameraSearchDTO);
	
	List<CameraDTO> convertCamerasToCameraDTOs(List<Camera> cameras, CameraConvertCriteriaDTO convertCriteria);

	CameraDTO getCameraDTOById(Integer cameraId);







}






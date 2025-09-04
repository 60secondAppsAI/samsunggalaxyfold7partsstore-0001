package com.samsunggalaxyfold7partsstore.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.samsunggalaxyfold7partsstore.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.samsunggalaxyfold7partsstore.domain.Camera;
import com.samsunggalaxyfold7partsstore.dto.CameraDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraPageDTO;
import com.samsunggalaxyfold7partsstore.service.CameraService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/camera")
@RestController
public class CameraController {

	private final static Logger logger = LoggerFactory.getLogger(CameraController.class);

	@Autowired
	CameraService cameraService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Camera> getAll() {

		List<Camera> cameras = cameraService.findAll();
		
		return cameras;	
	}

	@GetMapping(value = "/{cameraId}")
	@ResponseBody
	public CameraDTO getCamera(@PathVariable Integer cameraId) {
		
		return (cameraService.getCameraDTOById(cameraId));
	}

 	@RequestMapping(value = "/addCamera", method = RequestMethod.POST)
	public ResponseEntity<?> addCamera(@RequestBody CameraDTO cameraDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cameraService.addCamera(cameraDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/cameras")
	public ResponseEntity<CameraPageDTO> getCameras(CameraSearchDTO cameraSearchDTO) {
 
		return cameraService.getCameras(cameraSearchDTO);
	}	

	@RequestMapping(value = "/updateCamera", method = RequestMethod.POST)
	public ResponseEntity<?> updateCamera(@RequestBody CameraDTO cameraDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cameraService.updateCamera(cameraDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

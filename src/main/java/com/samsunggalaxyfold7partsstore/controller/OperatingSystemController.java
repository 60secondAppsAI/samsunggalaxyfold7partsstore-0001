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

import com.samsunggalaxyfold7partsstore.domain.OperatingSystem;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.OperatingSystemPageDTO;
import com.samsunggalaxyfold7partsstore.service.OperatingSystemService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/operatingSystem")
@RestController
public class OperatingSystemController {

	private final static Logger logger = LoggerFactory.getLogger(OperatingSystemController.class);

	@Autowired
	OperatingSystemService operatingSystemService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<OperatingSystem> getAll() {

		List<OperatingSystem> operatingSystems = operatingSystemService.findAll();
		
		return operatingSystems;	
	}

	@GetMapping(value = "/{operatingSystemId}")
	@ResponseBody
	public OperatingSystemDTO getOperatingSystem(@PathVariable Integer operatingSystemId) {
		
		return (operatingSystemService.getOperatingSystemDTOById(operatingSystemId));
	}

 	@RequestMapping(value = "/addOperatingSystem", method = RequestMethod.POST)
	public ResponseEntity<?> addOperatingSystem(@RequestBody OperatingSystemDTO operatingSystemDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = operatingSystemService.addOperatingSystem(operatingSystemDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/operatingSystems")
	public ResponseEntity<OperatingSystemPageDTO> getOperatingSystems(OperatingSystemSearchDTO operatingSystemSearchDTO) {
 
		return operatingSystemService.getOperatingSystems(operatingSystemSearchDTO);
	}	

	@RequestMapping(value = "/updateOperatingSystem", method = RequestMethod.POST)
	public ResponseEntity<?> updateOperatingSystem(@RequestBody OperatingSystemDTO operatingSystemDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = operatingSystemService.updateOperatingSystem(operatingSystemDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

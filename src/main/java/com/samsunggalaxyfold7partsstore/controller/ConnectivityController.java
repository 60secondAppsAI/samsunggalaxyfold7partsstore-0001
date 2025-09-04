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

import com.samsunggalaxyfold7partsstore.domain.Connectivity;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivitySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityPageDTO;
import com.samsunggalaxyfold7partsstore.service.ConnectivityService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/connectivity")
@RestController
public class ConnectivityController {

	private final static Logger logger = LoggerFactory.getLogger(ConnectivityController.class);

	@Autowired
	ConnectivityService connectivityService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Connectivity> getAll() {

		List<Connectivity> connectivitys = connectivityService.findAll();
		
		return connectivitys;	
	}

	@GetMapping(value = "/{connectivityId}")
	@ResponseBody
	public ConnectivityDTO getConnectivity(@PathVariable Integer connectivityId) {
		
		return (connectivityService.getConnectivityDTOById(connectivityId));
	}

 	@RequestMapping(value = "/addConnectivity", method = RequestMethod.POST)
	public ResponseEntity<?> addConnectivity(@RequestBody ConnectivityDTO connectivityDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = connectivityService.addConnectivity(connectivityDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/connectivitys")
	public ResponseEntity<ConnectivityPageDTO> getConnectivitys(ConnectivitySearchDTO connectivitySearchDTO) {
 
		return connectivityService.getConnectivitys(connectivitySearchDTO);
	}	

	@RequestMapping(value = "/updateConnectivity", method = RequestMethod.POST)
	public ResponseEntity<?> updateConnectivity(@RequestBody ConnectivityDTO connectivityDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = connectivityService.updateConnectivity(connectivityDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

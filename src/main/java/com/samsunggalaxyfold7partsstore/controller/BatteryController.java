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

import com.samsunggalaxyfold7partsstore.domain.Battery;
import com.samsunggalaxyfold7partsstore.dto.BatteryDTO;
import com.samsunggalaxyfold7partsstore.dto.BatterySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.BatteryPageDTO;
import com.samsunggalaxyfold7partsstore.service.BatteryService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/battery")
@RestController
public class BatteryController {

	private final static Logger logger = LoggerFactory.getLogger(BatteryController.class);

	@Autowired
	BatteryService batteryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Battery> getAll() {

		List<Battery> batterys = batteryService.findAll();
		
		return batterys;	
	}

	@GetMapping(value = "/{batteryId}")
	@ResponseBody
	public BatteryDTO getBattery(@PathVariable Integer batteryId) {
		
		return (batteryService.getBatteryDTOById(batteryId));
	}

 	@RequestMapping(value = "/addBattery", method = RequestMethod.POST)
	public ResponseEntity<?> addBattery(@RequestBody BatteryDTO batteryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = batteryService.addBattery(batteryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/batterys")
	public ResponseEntity<BatteryPageDTO> getBatterys(BatterySearchDTO batterySearchDTO) {
 
		return batteryService.getBatterys(batterySearchDTO);
	}	

	@RequestMapping(value = "/updateBattery", method = RequestMethod.POST)
	public ResponseEntity<?> updateBattery(@RequestBody BatteryDTO batteryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = batteryService.updateBattery(batteryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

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

import com.samsunggalaxyfold7partsstore.domain.Accessory;
import com.samsunggalaxyfold7partsstore.dto.AccessoryDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessorySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.AccessoryPageDTO;
import com.samsunggalaxyfold7partsstore.service.AccessoryService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/accessory")
@RestController
public class AccessoryController {

	private final static Logger logger = LoggerFactory.getLogger(AccessoryController.class);

	@Autowired
	AccessoryService accessoryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Accessory> getAll() {

		List<Accessory> accessorys = accessoryService.findAll();
		
		return accessorys;	
	}

	@GetMapping(value = "/{accessoryId}")
	@ResponseBody
	public AccessoryDTO getAccessory(@PathVariable Integer accessoryId) {
		
		return (accessoryService.getAccessoryDTOById(accessoryId));
	}

 	@RequestMapping(value = "/addAccessory", method = RequestMethod.POST)
	public ResponseEntity<?> addAccessory(@RequestBody AccessoryDTO accessoryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessoryService.addAccessory(accessoryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/accessorys")
	public ResponseEntity<AccessoryPageDTO> getAccessorys(AccessorySearchDTO accessorySearchDTO) {
 
		return accessoryService.getAccessorys(accessorySearchDTO);
	}	

	@RequestMapping(value = "/updateAccessory", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccessory(@RequestBody AccessoryDTO accessoryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessoryService.updateAccessory(accessoryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

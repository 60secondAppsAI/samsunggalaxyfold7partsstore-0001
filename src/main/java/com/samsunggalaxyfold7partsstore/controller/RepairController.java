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

import com.samsunggalaxyfold7partsstore.domain.Repair;
import com.samsunggalaxyfold7partsstore.dto.RepairDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairPageDTO;
import com.samsunggalaxyfold7partsstore.service.RepairService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/repair")
@RestController
public class RepairController {

	private final static Logger logger = LoggerFactory.getLogger(RepairController.class);

	@Autowired
	RepairService repairService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Repair> getAll() {

		List<Repair> repairs = repairService.findAll();
		
		return repairs;	
	}

	@GetMapping(value = "/{repairId}")
	@ResponseBody
	public RepairDTO getRepair(@PathVariable Integer repairId) {
		
		return (repairService.getRepairDTOById(repairId));
	}

 	@RequestMapping(value = "/addRepair", method = RequestMethod.POST)
	public ResponseEntity<?> addRepair(@RequestBody RepairDTO repairDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = repairService.addRepair(repairDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/repairs")
	public ResponseEntity<RepairPageDTO> getRepairs(RepairSearchDTO repairSearchDTO) {
 
		return repairService.getRepairs(repairSearchDTO);
	}	

	@RequestMapping(value = "/updateRepair", method = RequestMethod.POST)
	public ResponseEntity<?> updateRepair(@RequestBody RepairDTO repairDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = repairService.updateRepair(repairDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

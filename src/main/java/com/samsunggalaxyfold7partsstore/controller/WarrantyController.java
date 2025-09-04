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

import com.samsunggalaxyfold7partsstore.domain.Warranty;
import com.samsunggalaxyfold7partsstore.dto.WarrantyDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantyPageDTO;
import com.samsunggalaxyfold7partsstore.service.WarrantyService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/warranty")
@RestController
public class WarrantyController {

	private final static Logger logger = LoggerFactory.getLogger(WarrantyController.class);

	@Autowired
	WarrantyService warrantyService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Warranty> getAll() {

		List<Warranty> warrantys = warrantyService.findAll();
		
		return warrantys;	
	}

	@GetMapping(value = "/{warrantyId}")
	@ResponseBody
	public WarrantyDTO getWarranty(@PathVariable Integer warrantyId) {
		
		return (warrantyService.getWarrantyDTOById(warrantyId));
	}

 	@RequestMapping(value = "/addWarranty", method = RequestMethod.POST)
	public ResponseEntity<?> addWarranty(@RequestBody WarrantyDTO warrantyDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = warrantyService.addWarranty(warrantyDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/warrantys")
	public ResponseEntity<WarrantyPageDTO> getWarrantys(WarrantySearchDTO warrantySearchDTO) {
 
		return warrantyService.getWarrantys(warrantySearchDTO);
	}	

	@RequestMapping(value = "/updateWarranty", method = RequestMethod.POST)
	public ResponseEntity<?> updateWarranty(@RequestBody WarrantyDTO warrantyDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = warrantyService.updateWarranty(warrantyDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

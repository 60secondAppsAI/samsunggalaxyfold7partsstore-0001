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

import com.samsunggalaxyfold7partsstore.domain.Phone;
import com.samsunggalaxyfold7partsstore.dto.PhoneDTO;
import com.samsunggalaxyfold7partsstore.dto.PhoneSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.PhonePageDTO;
import com.samsunggalaxyfold7partsstore.service.PhoneService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/phone")
@RestController
public class PhoneController {

	private final static Logger logger = LoggerFactory.getLogger(PhoneController.class);

	@Autowired
	PhoneService phoneService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Phone> getAll() {

		List<Phone> phones = phoneService.findAll();
		
		return phones;	
	}

	@GetMapping(value = "/{phoneId}")
	@ResponseBody
	public PhoneDTO getPhone(@PathVariable Integer phoneId) {
		
		return (phoneService.getPhoneDTOById(phoneId));
	}

 	@RequestMapping(value = "/addPhone", method = RequestMethod.POST)
	public ResponseEntity<?> addPhone(@RequestBody PhoneDTO phoneDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = phoneService.addPhone(phoneDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/phones")
	public ResponseEntity<PhonePageDTO> getPhones(PhoneSearchDTO phoneSearchDTO) {
 
		return phoneService.getPhones(phoneSearchDTO);
	}	

	@RequestMapping(value = "/updatePhone", method = RequestMethod.POST)
	public ResponseEntity<?> updatePhone(@RequestBody PhoneDTO phoneDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = phoneService.updatePhone(phoneDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

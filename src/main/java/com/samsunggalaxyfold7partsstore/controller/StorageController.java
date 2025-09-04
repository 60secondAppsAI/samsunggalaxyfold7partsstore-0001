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

import com.samsunggalaxyfold7partsstore.domain.Storage;
import com.samsunggalaxyfold7partsstore.dto.StorageDTO;
import com.samsunggalaxyfold7partsstore.dto.StorageSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.StoragePageDTO;
import com.samsunggalaxyfold7partsstore.service.StorageService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/storage")
@RestController
public class StorageController {

	private final static Logger logger = LoggerFactory.getLogger(StorageController.class);

	@Autowired
	StorageService storageService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Storage> getAll() {

		List<Storage> storages = storageService.findAll();
		
		return storages;	
	}

	@GetMapping(value = "/{storageId}")
	@ResponseBody
	public StorageDTO getStorage(@PathVariable Integer storageId) {
		
		return (storageService.getStorageDTOById(storageId));
	}

 	@RequestMapping(value = "/addStorage", method = RequestMethod.POST)
	public ResponseEntity<?> addStorage(@RequestBody StorageDTO storageDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = storageService.addStorage(storageDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/storages")
	public ResponseEntity<StoragePageDTO> getStorages(StorageSearchDTO storageSearchDTO) {
 
		return storageService.getStorages(storageSearchDTO);
	}	

	@RequestMapping(value = "/updateStorage", method = RequestMethod.POST)
	public ResponseEntity<?> updateStorage(@RequestBody StorageDTO storageDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = storageService.updateStorage(storageDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

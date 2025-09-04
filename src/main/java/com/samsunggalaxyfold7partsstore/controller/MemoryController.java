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

import com.samsunggalaxyfold7partsstore.domain.Memory;
import com.samsunggalaxyfold7partsstore.dto.MemoryDTO;
import com.samsunggalaxyfold7partsstore.dto.MemorySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.MemoryPageDTO;
import com.samsunggalaxyfold7partsstore.service.MemoryService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/memory")
@RestController
public class MemoryController {

	private final static Logger logger = LoggerFactory.getLogger(MemoryController.class);

	@Autowired
	MemoryService memoryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Memory> getAll() {

		List<Memory> memorys = memoryService.findAll();
		
		return memorys;	
	}

	@GetMapping(value = "/{memoryId}")
	@ResponseBody
	public MemoryDTO getMemory(@PathVariable Integer memoryId) {
		
		return (memoryService.getMemoryDTOById(memoryId));
	}

 	@RequestMapping(value = "/addMemory", method = RequestMethod.POST)
	public ResponseEntity<?> addMemory(@RequestBody MemoryDTO memoryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = memoryService.addMemory(memoryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/memorys")
	public ResponseEntity<MemoryPageDTO> getMemorys(MemorySearchDTO memorySearchDTO) {
 
		return memoryService.getMemorys(memorySearchDTO);
	}	

	@RequestMapping(value = "/updateMemory", method = RequestMethod.POST)
	public ResponseEntity<?> updateMemory(@RequestBody MemoryDTO memoryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = memoryService.updateMemory(memoryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

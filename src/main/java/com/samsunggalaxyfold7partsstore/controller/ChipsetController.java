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

import com.samsunggalaxyfold7partsstore.domain.Chipset;
import com.samsunggalaxyfold7partsstore.dto.ChipsetDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ChipsetPageDTO;
import com.samsunggalaxyfold7partsstore.service.ChipsetService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/chipset")
@RestController
public class ChipsetController {

	private final static Logger logger = LoggerFactory.getLogger(ChipsetController.class);

	@Autowired
	ChipsetService chipsetService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Chipset> getAll() {

		List<Chipset> chipsets = chipsetService.findAll();
		
		return chipsets;	
	}

	@GetMapping(value = "/{chipsetId}")
	@ResponseBody
	public ChipsetDTO getChipset(@PathVariable Integer chipsetId) {
		
		return (chipsetService.getChipsetDTOById(chipsetId));
	}

 	@RequestMapping(value = "/addChipset", method = RequestMethod.POST)
	public ResponseEntity<?> addChipset(@RequestBody ChipsetDTO chipsetDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = chipsetService.addChipset(chipsetDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/chipsets")
	public ResponseEntity<ChipsetPageDTO> getChipsets(ChipsetSearchDTO chipsetSearchDTO) {
 
		return chipsetService.getChipsets(chipsetSearchDTO);
	}	

	@RequestMapping(value = "/updateChipset", method = RequestMethod.POST)
	public ResponseEntity<?> updateChipset(@RequestBody ChipsetDTO chipsetDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = chipsetService.updateChipset(chipsetDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

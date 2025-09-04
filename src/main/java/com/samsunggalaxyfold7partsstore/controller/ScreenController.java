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

import com.samsunggalaxyfold7partsstore.domain.Screen;
import com.samsunggalaxyfold7partsstore.dto.ScreenDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenPageDTO;
import com.samsunggalaxyfold7partsstore.service.ScreenService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/screen")
@RestController
public class ScreenController {

	private final static Logger logger = LoggerFactory.getLogger(ScreenController.class);

	@Autowired
	ScreenService screenService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Screen> getAll() {

		List<Screen> screens = screenService.findAll();
		
		return screens;	
	}

	@GetMapping(value = "/{screenId}")
	@ResponseBody
	public ScreenDTO getScreen(@PathVariable Integer screenId) {
		
		return (screenService.getScreenDTOById(screenId));
	}

 	@RequestMapping(value = "/addScreen", method = RequestMethod.POST)
	public ResponseEntity<?> addScreen(@RequestBody ScreenDTO screenDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = screenService.addScreen(screenDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/screens")
	public ResponseEntity<ScreenPageDTO> getScreens(ScreenSearchDTO screenSearchDTO) {
 
		return screenService.getScreens(screenSearchDTO);
	}	

	@RequestMapping(value = "/updateScreen", method = RequestMethod.POST)
	public ResponseEntity<?> updateScreen(@RequestBody ScreenDTO screenDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = screenService.updateScreen(screenDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

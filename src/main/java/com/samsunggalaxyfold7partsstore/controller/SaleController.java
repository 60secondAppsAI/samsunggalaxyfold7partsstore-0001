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

import com.samsunggalaxyfold7partsstore.domain.Sale;
import com.samsunggalaxyfold7partsstore.dto.SaleDTO;
import com.samsunggalaxyfold7partsstore.dto.SaleSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.SalePageDTO;
import com.samsunggalaxyfold7partsstore.service.SaleService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/sale")
@RestController
public class SaleController {

	private final static Logger logger = LoggerFactory.getLogger(SaleController.class);

	@Autowired
	SaleService saleService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Sale> getAll() {

		List<Sale> sales = saleService.findAll();
		
		return sales;	
	}

	@GetMapping(value = "/{saleId}")
	@ResponseBody
	public SaleDTO getSale(@PathVariable Integer saleId) {
		
		return (saleService.getSaleDTOById(saleId));
	}

 	@RequestMapping(value = "/addSale", method = RequestMethod.POST)
	public ResponseEntity<?> addSale(@RequestBody SaleDTO saleDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = saleService.addSale(saleDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/sales")
	public ResponseEntity<SalePageDTO> getSales(SaleSearchDTO saleSearchDTO) {
 
		return saleService.getSales(saleSearchDTO);
	}	

	@RequestMapping(value = "/updateSale", method = RequestMethod.POST)
	public ResponseEntity<?> updateSale(@RequestBody SaleDTO saleDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = saleService.updateSale(saleDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

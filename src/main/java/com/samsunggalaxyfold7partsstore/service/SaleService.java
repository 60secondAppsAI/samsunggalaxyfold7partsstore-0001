package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Sale;
import com.samsunggalaxyfold7partsstore.dto.SaleDTO;
import com.samsunggalaxyfold7partsstore.dto.SaleSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.SalePageDTO;
import com.samsunggalaxyfold7partsstore.dto.SaleConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SaleService extends GenericService<Sale, Integer> {

	List<Sale> findAll();

	ResultDTO addSale(SaleDTO saleDTO, RequestDTO requestDTO);

	ResultDTO updateSale(SaleDTO saleDTO, RequestDTO requestDTO);

    Page<Sale> getAllSales(Pageable pageable);

    Page<Sale> getAllSales(Specification<Sale> spec, Pageable pageable);

	ResponseEntity<SalePageDTO> getSales(SaleSearchDTO saleSearchDTO);
	
	List<SaleDTO> convertSalesToSaleDTOs(List<Sale> sales, SaleConvertCriteriaDTO convertCriteria);

	SaleDTO getSaleDTOById(Integer saleId);







}






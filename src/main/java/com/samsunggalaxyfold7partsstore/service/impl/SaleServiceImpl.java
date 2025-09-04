package com.samsunggalaxyfold7partsstore.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.service.impl.GenericServiceImpl;
import com.samsunggalaxyfold7partsstore.dao.SaleDAO;
import com.samsunggalaxyfold7partsstore.domain.Sale;
import com.samsunggalaxyfold7partsstore.dto.SaleDTO;
import com.samsunggalaxyfold7partsstore.dto.SaleSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.SalePageDTO;
import com.samsunggalaxyfold7partsstore.dto.SaleConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.SaleService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class SaleServiceImpl extends GenericServiceImpl<Sale, Integer> implements SaleService {

    private final static Logger logger = LoggerFactory.getLogger(SaleServiceImpl.class);

	@Autowired
	SaleDAO saleDao;

	


	@Override
	public GenericDAO<Sale, Integer> getDAO() {
		return (GenericDAO<Sale, Integer>) saleDao;
	}
	
	public List<Sale> findAll () {
		List<Sale> sales = saleDao.findAll();
		
		return sales;	
		
	}

	public ResultDTO addSale(SaleDTO saleDTO, RequestDTO requestDTO) {

		Sale sale = new Sale();

		sale.setSaleId(saleDTO.getSaleId());


		sale.setDate(saleDTO.getDate());


		sale.setCustomerId(saleDTO.getCustomerId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		sale = saleDao.save(sale);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Sale> getAllSales(Pageable pageable) {
		return saleDao.findAll(pageable);
	}

	public Page<Sale> getAllSales(Specification<Sale> spec, Pageable pageable) {
		return saleDao.findAll(spec, pageable);
	}

	public ResponseEntity<SalePageDTO> getSales(SaleSearchDTO saleSearchDTO) {
	
			Integer saleId = saleSearchDTO.getSaleId(); 
   			Integer customerId = saleSearchDTO.getCustomerId(); 
 			String sortBy = saleSearchDTO.getSortBy();
			String sortOrder = saleSearchDTO.getSortOrder();
			String searchQuery = saleSearchDTO.getSearchQuery();
			Integer page = saleSearchDTO.getPage();
			Integer size = saleSearchDTO.getSize();

	        Specification<Sale> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, saleId, "saleId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, customerId, "customerId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Sale> sales = this.getAllSales(spec, pageable);
		
		//System.out.println(String.valueOf(sales.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(sales.getTotalPages()));
		
		List<Sale> salesList = sales.getContent();
		
		SaleConvertCriteriaDTO convertCriteria = new SaleConvertCriteriaDTO();
		List<SaleDTO> saleDTOs = this.convertSalesToSaleDTOs(salesList,convertCriteria);
		
		SalePageDTO salePageDTO = new SalePageDTO();
		salePageDTO.setSales(saleDTOs);
		salePageDTO.setTotalElements(sales.getTotalElements());
		return ResponseEntity.ok(salePageDTO);
	}

	public List<SaleDTO> convertSalesToSaleDTOs(List<Sale> sales, SaleConvertCriteriaDTO convertCriteria) {
		
		List<SaleDTO> saleDTOs = new ArrayList<SaleDTO>();
		
		for (Sale sale : sales) {
			saleDTOs.add(convertSaleToSaleDTO(sale,convertCriteria));
		}
		
		return saleDTOs;

	}
	
	public SaleDTO convertSaleToSaleDTO(Sale sale, SaleConvertCriteriaDTO convertCriteria) {
		
		SaleDTO saleDTO = new SaleDTO();
		
		saleDTO.setSaleId(sale.getSaleId());

	
		saleDTO.setDate(sale.getDate());

	
		saleDTO.setCustomerId(sale.getCustomerId());

	

		
		return saleDTO;
	}

	public ResultDTO updateSale(SaleDTO saleDTO, RequestDTO requestDTO) {
		
		Sale sale = saleDao.getById(saleDTO.getSaleId());

		sale.setSaleId(ControllerUtils.setValue(sale.getSaleId(), saleDTO.getSaleId()));

		sale.setDate(ControllerUtils.setValue(sale.getDate(), saleDTO.getDate()));

		sale.setCustomerId(ControllerUtils.setValue(sale.getCustomerId(), saleDTO.getCustomerId()));



        sale = saleDao.save(sale);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SaleDTO getSaleDTOById(Integer saleId) {
	
		Sale sale = saleDao.getById(saleId);
			
		
		SaleConvertCriteriaDTO convertCriteria = new SaleConvertCriteriaDTO();
		return(this.convertSaleToSaleDTO(sale,convertCriteria));
	}







}

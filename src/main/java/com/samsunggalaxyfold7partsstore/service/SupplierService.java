package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Supplier;
import com.samsunggalaxyfold7partsstore.dto.SupplierDTO;
import com.samsunggalaxyfold7partsstore.dto.SupplierSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.SupplierPageDTO;
import com.samsunggalaxyfold7partsstore.dto.SupplierConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SupplierService extends GenericService<Supplier, Integer> {

	List<Supplier> findAll();

	ResultDTO addSupplier(SupplierDTO supplierDTO, RequestDTO requestDTO);

	ResultDTO updateSupplier(SupplierDTO supplierDTO, RequestDTO requestDTO);

    Page<Supplier> getAllSuppliers(Pageable pageable);

    Page<Supplier> getAllSuppliers(Specification<Supplier> spec, Pageable pageable);

	ResponseEntity<SupplierPageDTO> getSuppliers(SupplierSearchDTO supplierSearchDTO);
	
	List<SupplierDTO> convertSuppliersToSupplierDTOs(List<Supplier> suppliers, SupplierConvertCriteriaDTO convertCriteria);

	SupplierDTO getSupplierDTOById(Integer supplierId);







}






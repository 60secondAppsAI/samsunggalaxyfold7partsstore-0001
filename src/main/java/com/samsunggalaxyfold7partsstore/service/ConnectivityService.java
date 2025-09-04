package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Connectivity;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivitySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityPageDTO;
import com.samsunggalaxyfold7partsstore.dto.ConnectivityConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ConnectivityService extends GenericService<Connectivity, Integer> {

	List<Connectivity> findAll();

	ResultDTO addConnectivity(ConnectivityDTO connectivityDTO, RequestDTO requestDTO);

	ResultDTO updateConnectivity(ConnectivityDTO connectivityDTO, RequestDTO requestDTO);

    Page<Connectivity> getAllConnectivitys(Pageable pageable);

    Page<Connectivity> getAllConnectivitys(Specification<Connectivity> spec, Pageable pageable);

	ResponseEntity<ConnectivityPageDTO> getConnectivitys(ConnectivitySearchDTO connectivitySearchDTO);
	
	List<ConnectivityDTO> convertConnectivitysToConnectivityDTOs(List<Connectivity> connectivitys, ConnectivityConvertCriteriaDTO convertCriteria);

	ConnectivityDTO getConnectivityDTOById(Integer connectivityId);







}






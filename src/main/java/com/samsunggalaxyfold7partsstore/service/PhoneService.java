package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Phone;
import com.samsunggalaxyfold7partsstore.dto.PhoneDTO;
import com.samsunggalaxyfold7partsstore.dto.PhoneSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.PhonePageDTO;
import com.samsunggalaxyfold7partsstore.dto.PhoneConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PhoneService extends GenericService<Phone, Integer> {

	List<Phone> findAll();

	ResultDTO addPhone(PhoneDTO phoneDTO, RequestDTO requestDTO);

	ResultDTO updatePhone(PhoneDTO phoneDTO, RequestDTO requestDTO);

    Page<Phone> getAllPhones(Pageable pageable);

    Page<Phone> getAllPhones(Specification<Phone> spec, Pageable pageable);

	ResponseEntity<PhonePageDTO> getPhones(PhoneSearchDTO phoneSearchDTO);
	
	List<PhoneDTO> convertPhonesToPhoneDTOs(List<Phone> phones, PhoneConvertCriteriaDTO convertCriteria);

	PhoneDTO getPhoneDTOById(Integer phoneId);







}






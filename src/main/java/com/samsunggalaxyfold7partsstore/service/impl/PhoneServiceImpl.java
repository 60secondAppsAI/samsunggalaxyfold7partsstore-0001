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
import com.samsunggalaxyfold7partsstore.dao.PhoneDAO;
import com.samsunggalaxyfold7partsstore.domain.Phone;
import com.samsunggalaxyfold7partsstore.dto.PhoneDTO;
import com.samsunggalaxyfold7partsstore.dto.PhoneSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.PhonePageDTO;
import com.samsunggalaxyfold7partsstore.dto.PhoneConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.PhoneService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class PhoneServiceImpl extends GenericServiceImpl<Phone, Integer> implements PhoneService {

    private final static Logger logger = LoggerFactory.getLogger(PhoneServiceImpl.class);

	@Autowired
	PhoneDAO phoneDao;

	


	@Override
	public GenericDAO<Phone, Integer> getDAO() {
		return (GenericDAO<Phone, Integer>) phoneDao;
	}
	
	public List<Phone> findAll () {
		List<Phone> phones = phoneDao.findAll();
		
		return phones;	
		
	}

	public ResultDTO addPhone(PhoneDTO phoneDTO, RequestDTO requestDTO) {

		Phone phone = new Phone();

		phone.setPhoneId(phoneDTO.getPhoneId());


		phone.setModelNumber(phoneDTO.getModelNumber());


		phone.setReleaseDate(phoneDTO.getReleaseDate());


		phone.setPrice(phoneDTO.getPrice());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		phone = phoneDao.save(phone);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Phone> getAllPhones(Pageable pageable) {
		return phoneDao.findAll(pageable);
	}

	public Page<Phone> getAllPhones(Specification<Phone> spec, Pageable pageable) {
		return phoneDao.findAll(spec, pageable);
	}

	public ResponseEntity<PhonePageDTO> getPhones(PhoneSearchDTO phoneSearchDTO) {
	
			Integer phoneId = phoneSearchDTO.getPhoneId(); 
 			String modelNumber = phoneSearchDTO.getModelNumber(); 
    			String sortBy = phoneSearchDTO.getSortBy();
			String sortOrder = phoneSearchDTO.getSortOrder();
			String searchQuery = phoneSearchDTO.getSearchQuery();
			Integer page = phoneSearchDTO.getPage();
			Integer size = phoneSearchDTO.getSize();

	        Specification<Phone> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, modelNumber, "modelNumber"); 
			
 			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("modelNumber")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Phone> phones = this.getAllPhones(spec, pageable);
		
		//System.out.println(String.valueOf(phones.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(phones.getTotalPages()));
		
		List<Phone> phonesList = phones.getContent();
		
		PhoneConvertCriteriaDTO convertCriteria = new PhoneConvertCriteriaDTO();
		List<PhoneDTO> phoneDTOs = this.convertPhonesToPhoneDTOs(phonesList,convertCriteria);
		
		PhonePageDTO phonePageDTO = new PhonePageDTO();
		phonePageDTO.setPhones(phoneDTOs);
		phonePageDTO.setTotalElements(phones.getTotalElements());
		return ResponseEntity.ok(phonePageDTO);
	}

	public List<PhoneDTO> convertPhonesToPhoneDTOs(List<Phone> phones, PhoneConvertCriteriaDTO convertCriteria) {
		
		List<PhoneDTO> phoneDTOs = new ArrayList<PhoneDTO>();
		
		for (Phone phone : phones) {
			phoneDTOs.add(convertPhoneToPhoneDTO(phone,convertCriteria));
		}
		
		return phoneDTOs;

	}
	
	public PhoneDTO convertPhoneToPhoneDTO(Phone phone, PhoneConvertCriteriaDTO convertCriteria) {
		
		PhoneDTO phoneDTO = new PhoneDTO();
		
		phoneDTO.setPhoneId(phone.getPhoneId());

	
		phoneDTO.setModelNumber(phone.getModelNumber());

	
		phoneDTO.setReleaseDate(phone.getReleaseDate());

	
		phoneDTO.setPrice(phone.getPrice());

	

		
		return phoneDTO;
	}

	public ResultDTO updatePhone(PhoneDTO phoneDTO, RequestDTO requestDTO) {
		
		Phone phone = phoneDao.getById(phoneDTO.getPhoneId());

		phone.setPhoneId(ControllerUtils.setValue(phone.getPhoneId(), phoneDTO.getPhoneId()));

		phone.setModelNumber(ControllerUtils.setValue(phone.getModelNumber(), phoneDTO.getModelNumber()));

		phone.setReleaseDate(ControllerUtils.setValue(phone.getReleaseDate(), phoneDTO.getReleaseDate()));

		phone.setPrice(ControllerUtils.setValue(phone.getPrice(), phoneDTO.getPrice()));



        phone = phoneDao.save(phone);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PhoneDTO getPhoneDTOById(Integer phoneId) {
	
		Phone phone = phoneDao.getById(phoneId);
			
		
		PhoneConvertCriteriaDTO convertCriteria = new PhoneConvertCriteriaDTO();
		return(this.convertPhoneToPhoneDTO(phone,convertCriteria));
	}







}

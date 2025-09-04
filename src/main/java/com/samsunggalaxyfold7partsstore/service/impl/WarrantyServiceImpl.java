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
import com.samsunggalaxyfold7partsstore.dao.WarrantyDAO;
import com.samsunggalaxyfold7partsstore.domain.Warranty;
import com.samsunggalaxyfold7partsstore.dto.WarrantyDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantyPageDTO;
import com.samsunggalaxyfold7partsstore.dto.WarrantyConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.WarrantyService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class WarrantyServiceImpl extends GenericServiceImpl<Warranty, Integer> implements WarrantyService {

    private final static Logger logger = LoggerFactory.getLogger(WarrantyServiceImpl.class);

	@Autowired
	WarrantyDAO warrantyDao;

	


	@Override
	public GenericDAO<Warranty, Integer> getDAO() {
		return (GenericDAO<Warranty, Integer>) warrantyDao;
	}
	
	public List<Warranty> findAll () {
		List<Warranty> warrantys = warrantyDao.findAll();
		
		return warrantys;	
		
	}

	public ResultDTO addWarranty(WarrantyDTO warrantyDTO, RequestDTO requestDTO) {

		Warranty warranty = new Warranty();

		warranty.setWarrantyId(warrantyDTO.getWarrantyId());


		warranty.setDuration(warrantyDTO.getDuration());


		warranty.setPhoneId(warrantyDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		warranty = warrantyDao.save(warranty);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Warranty> getAllWarrantys(Pageable pageable) {
		return warrantyDao.findAll(pageable);
	}

	public Page<Warranty> getAllWarrantys(Specification<Warranty> spec, Pageable pageable) {
		return warrantyDao.findAll(spec, pageable);
	}

	public ResponseEntity<WarrantyPageDTO> getWarrantys(WarrantySearchDTO warrantySearchDTO) {
	
			Integer warrantyId = warrantySearchDTO.getWarrantyId(); 
  			Integer phoneId = warrantySearchDTO.getPhoneId(); 
 			String sortBy = warrantySearchDTO.getSortBy();
			String sortOrder = warrantySearchDTO.getSortOrder();
			String searchQuery = warrantySearchDTO.getSearchQuery();
			Integer page = warrantySearchDTO.getPage();
			Integer size = warrantySearchDTO.getSize();

	        Specification<Warranty> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, warrantyId, "warrantyId"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			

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

		Page<Warranty> warrantys = this.getAllWarrantys(spec, pageable);
		
		//System.out.println(String.valueOf(warrantys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(warrantys.getTotalPages()));
		
		List<Warranty> warrantysList = warrantys.getContent();
		
		WarrantyConvertCriteriaDTO convertCriteria = new WarrantyConvertCriteriaDTO();
		List<WarrantyDTO> warrantyDTOs = this.convertWarrantysToWarrantyDTOs(warrantysList,convertCriteria);
		
		WarrantyPageDTO warrantyPageDTO = new WarrantyPageDTO();
		warrantyPageDTO.setWarrantys(warrantyDTOs);
		warrantyPageDTO.setTotalElements(warrantys.getTotalElements());
		return ResponseEntity.ok(warrantyPageDTO);
	}

	public List<WarrantyDTO> convertWarrantysToWarrantyDTOs(List<Warranty> warrantys, WarrantyConvertCriteriaDTO convertCriteria) {
		
		List<WarrantyDTO> warrantyDTOs = new ArrayList<WarrantyDTO>();
		
		for (Warranty warranty : warrantys) {
			warrantyDTOs.add(convertWarrantyToWarrantyDTO(warranty,convertCriteria));
		}
		
		return warrantyDTOs;

	}
	
	public WarrantyDTO convertWarrantyToWarrantyDTO(Warranty warranty, WarrantyConvertCriteriaDTO convertCriteria) {
		
		WarrantyDTO warrantyDTO = new WarrantyDTO();
		
		warrantyDTO.setWarrantyId(warranty.getWarrantyId());

	
		warrantyDTO.setDuration(warranty.getDuration());

	
		warrantyDTO.setPhoneId(warranty.getPhoneId());

	

		
		return warrantyDTO;
	}

	public ResultDTO updateWarranty(WarrantyDTO warrantyDTO, RequestDTO requestDTO) {
		
		Warranty warranty = warrantyDao.getById(warrantyDTO.getWarrantyId());

		warranty.setWarrantyId(ControllerUtils.setValue(warranty.getWarrantyId(), warrantyDTO.getWarrantyId()));

		warranty.setDuration(ControllerUtils.setValue(warranty.getDuration(), warrantyDTO.getDuration()));

		warranty.setPhoneId(ControllerUtils.setValue(warranty.getPhoneId(), warrantyDTO.getPhoneId()));



        warranty = warrantyDao.save(warranty);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public WarrantyDTO getWarrantyDTOById(Integer warrantyId) {
	
		Warranty warranty = warrantyDao.getById(warrantyId);
			
		
		WarrantyConvertCriteriaDTO convertCriteria = new WarrantyConvertCriteriaDTO();
		return(this.convertWarrantyToWarrantyDTO(warranty,convertCriteria));
	}







}

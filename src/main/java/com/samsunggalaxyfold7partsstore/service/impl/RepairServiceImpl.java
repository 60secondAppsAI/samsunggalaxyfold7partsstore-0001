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
import com.samsunggalaxyfold7partsstore.dao.RepairDAO;
import com.samsunggalaxyfold7partsstore.domain.Repair;
import com.samsunggalaxyfold7partsstore.dto.RepairDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairPageDTO;
import com.samsunggalaxyfold7partsstore.dto.RepairConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.RepairService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class RepairServiceImpl extends GenericServiceImpl<Repair, Integer> implements RepairService {

    private final static Logger logger = LoggerFactory.getLogger(RepairServiceImpl.class);

	@Autowired
	RepairDAO repairDao;

	


	@Override
	public GenericDAO<Repair, Integer> getDAO() {
		return (GenericDAO<Repair, Integer>) repairDao;
	}
	
	public List<Repair> findAll () {
		List<Repair> repairs = repairDao.findAll();
		
		return repairs;	
		
	}

	public ResultDTO addRepair(RepairDTO repairDTO, RequestDTO requestDTO) {

		Repair repair = new Repair();

		repair.setRepairId(repairDTO.getRepairId());


		repair.setPhoneId(repairDTO.getPhoneId());


		repair.setDate(repairDTO.getDate());


		repair.setEmployeeId(repairDTO.getEmployeeId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		repair = repairDao.save(repair);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Repair> getAllRepairs(Pageable pageable) {
		return repairDao.findAll(pageable);
	}

	public Page<Repair> getAllRepairs(Specification<Repair> spec, Pageable pageable) {
		return repairDao.findAll(spec, pageable);
	}

	public ResponseEntity<RepairPageDTO> getRepairs(RepairSearchDTO repairSearchDTO) {
	
			Integer repairId = repairSearchDTO.getRepairId(); 
 			Integer phoneId = repairSearchDTO.getPhoneId(); 
   			Integer employeeId = repairSearchDTO.getEmployeeId(); 
 			String sortBy = repairSearchDTO.getSortBy();
			String sortOrder = repairSearchDTO.getSortOrder();
			String searchQuery = repairSearchDTO.getSearchQuery();
			Integer page = repairSearchDTO.getPage();
			Integer size = repairSearchDTO.getSize();

	        Specification<Repair> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, repairId, "repairId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, employeeId, "employeeId"); 
			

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

		Page<Repair> repairs = this.getAllRepairs(spec, pageable);
		
		//System.out.println(String.valueOf(repairs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(repairs.getTotalPages()));
		
		List<Repair> repairsList = repairs.getContent();
		
		RepairConvertCriteriaDTO convertCriteria = new RepairConvertCriteriaDTO();
		List<RepairDTO> repairDTOs = this.convertRepairsToRepairDTOs(repairsList,convertCriteria);
		
		RepairPageDTO repairPageDTO = new RepairPageDTO();
		repairPageDTO.setRepairs(repairDTOs);
		repairPageDTO.setTotalElements(repairs.getTotalElements());
		return ResponseEntity.ok(repairPageDTO);
	}

	public List<RepairDTO> convertRepairsToRepairDTOs(List<Repair> repairs, RepairConvertCriteriaDTO convertCriteria) {
		
		List<RepairDTO> repairDTOs = new ArrayList<RepairDTO>();
		
		for (Repair repair : repairs) {
			repairDTOs.add(convertRepairToRepairDTO(repair,convertCriteria));
		}
		
		return repairDTOs;

	}
	
	public RepairDTO convertRepairToRepairDTO(Repair repair, RepairConvertCriteriaDTO convertCriteria) {
		
		RepairDTO repairDTO = new RepairDTO();
		
		repairDTO.setRepairId(repair.getRepairId());

	
		repairDTO.setPhoneId(repair.getPhoneId());

	
		repairDTO.setDate(repair.getDate());

	
		repairDTO.setEmployeeId(repair.getEmployeeId());

	

		
		return repairDTO;
	}

	public ResultDTO updateRepair(RepairDTO repairDTO, RequestDTO requestDTO) {
		
		Repair repair = repairDao.getById(repairDTO.getRepairId());

		repair.setRepairId(ControllerUtils.setValue(repair.getRepairId(), repairDTO.getRepairId()));

		repair.setPhoneId(ControllerUtils.setValue(repair.getPhoneId(), repairDTO.getPhoneId()));

		repair.setDate(ControllerUtils.setValue(repair.getDate(), repairDTO.getDate()));

		repair.setEmployeeId(ControllerUtils.setValue(repair.getEmployeeId(), repairDTO.getEmployeeId()));



        repair = repairDao.save(repair);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public RepairDTO getRepairDTOById(Integer repairId) {
	
		Repair repair = repairDao.getById(repairId);
			
		
		RepairConvertCriteriaDTO convertCriteria = new RepairConvertCriteriaDTO();
		return(this.convertRepairToRepairDTO(repair,convertCriteria));
	}







}

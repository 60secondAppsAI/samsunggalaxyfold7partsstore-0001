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
import com.samsunggalaxyfold7partsstore.dao.BatteryDAO;
import com.samsunggalaxyfold7partsstore.domain.Battery;
import com.samsunggalaxyfold7partsstore.dto.BatteryDTO;
import com.samsunggalaxyfold7partsstore.dto.BatterySearchDTO;
import com.samsunggalaxyfold7partsstore.dto.BatteryPageDTO;
import com.samsunggalaxyfold7partsstore.dto.BatteryConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.BatteryService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class BatteryServiceImpl extends GenericServiceImpl<Battery, Integer> implements BatteryService {

    private final static Logger logger = LoggerFactory.getLogger(BatteryServiceImpl.class);

	@Autowired
	BatteryDAO batteryDao;

	


	@Override
	public GenericDAO<Battery, Integer> getDAO() {
		return (GenericDAO<Battery, Integer>) batteryDao;
	}
	
	public List<Battery> findAll () {
		List<Battery> batterys = batteryDao.findAll();
		
		return batterys;	
		
	}

	public ResultDTO addBattery(BatteryDTO batteryDTO, RequestDTO requestDTO) {

		Battery battery = new Battery();

		battery.setBatteryId(batteryDTO.getBatteryId());


		battery.setCapacity(batteryDTO.getCapacity());


		battery.setType(batteryDTO.getType());


		battery.setPhoneId(batteryDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		battery = batteryDao.save(battery);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Battery> getAllBatterys(Pageable pageable) {
		return batteryDao.findAll(pageable);
	}

	public Page<Battery> getAllBatterys(Specification<Battery> spec, Pageable pageable) {
		return batteryDao.findAll(spec, pageable);
	}

	public ResponseEntity<BatteryPageDTO> getBatterys(BatterySearchDTO batterySearchDTO) {
	
			Integer batteryId = batterySearchDTO.getBatteryId(); 
  			String type = batterySearchDTO.getType(); 
 			Integer phoneId = batterySearchDTO.getPhoneId(); 
 			String sortBy = batterySearchDTO.getSortBy();
			String sortOrder = batterySearchDTO.getSortOrder();
			String searchQuery = batterySearchDTO.getSearchQuery();
			Integer page = batterySearchDTO.getPage();
			Integer size = batterySearchDTO.getSize();

	        Specification<Battery> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, batteryId, "batteryId"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, type, "type"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneId, "phoneId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("type")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Battery> batterys = this.getAllBatterys(spec, pageable);
		
		//System.out.println(String.valueOf(batterys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(batterys.getTotalPages()));
		
		List<Battery> batterysList = batterys.getContent();
		
		BatteryConvertCriteriaDTO convertCriteria = new BatteryConvertCriteriaDTO();
		List<BatteryDTO> batteryDTOs = this.convertBatterysToBatteryDTOs(batterysList,convertCriteria);
		
		BatteryPageDTO batteryPageDTO = new BatteryPageDTO();
		batteryPageDTO.setBatterys(batteryDTOs);
		batteryPageDTO.setTotalElements(batterys.getTotalElements());
		return ResponseEntity.ok(batteryPageDTO);
	}

	public List<BatteryDTO> convertBatterysToBatteryDTOs(List<Battery> batterys, BatteryConvertCriteriaDTO convertCriteria) {
		
		List<BatteryDTO> batteryDTOs = new ArrayList<BatteryDTO>();
		
		for (Battery battery : batterys) {
			batteryDTOs.add(convertBatteryToBatteryDTO(battery,convertCriteria));
		}
		
		return batteryDTOs;

	}
	
	public BatteryDTO convertBatteryToBatteryDTO(Battery battery, BatteryConvertCriteriaDTO convertCriteria) {
		
		BatteryDTO batteryDTO = new BatteryDTO();
		
		batteryDTO.setBatteryId(battery.getBatteryId());

	
		batteryDTO.setCapacity(battery.getCapacity());

	
		batteryDTO.setType(battery.getType());

	
		batteryDTO.setPhoneId(battery.getPhoneId());

	

		
		return batteryDTO;
	}

	public ResultDTO updateBattery(BatteryDTO batteryDTO, RequestDTO requestDTO) {
		
		Battery battery = batteryDao.getById(batteryDTO.getBatteryId());

		battery.setBatteryId(ControllerUtils.setValue(battery.getBatteryId(), batteryDTO.getBatteryId()));

		battery.setCapacity(ControllerUtils.setValue(battery.getCapacity(), batteryDTO.getCapacity()));

		battery.setType(ControllerUtils.setValue(battery.getType(), batteryDTO.getType()));

		battery.setPhoneId(ControllerUtils.setValue(battery.getPhoneId(), batteryDTO.getPhoneId()));



        battery = batteryDao.save(battery);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BatteryDTO getBatteryDTOById(Integer batteryId) {
	
		Battery battery = batteryDao.getById(batteryId);
			
		
		BatteryConvertCriteriaDTO convertCriteria = new BatteryConvertCriteriaDTO();
		return(this.convertBatteryToBatteryDTO(battery,convertCriteria));
	}







}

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
import com.samsunggalaxyfold7partsstore.dao.CameraDAO;
import com.samsunggalaxyfold7partsstore.domain.Camera;
import com.samsunggalaxyfold7partsstore.dto.CameraDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraPageDTO;
import com.samsunggalaxyfold7partsstore.dto.CameraConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import com.samsunggalaxyfold7partsstore.service.CameraService;
import com.samsunggalaxyfold7partsstore.util.ControllerUtils;





@Service
public class CameraServiceImpl extends GenericServiceImpl<Camera, Integer> implements CameraService {

    private final static Logger logger = LoggerFactory.getLogger(CameraServiceImpl.class);

	@Autowired
	CameraDAO cameraDao;

	


	@Override
	public GenericDAO<Camera, Integer> getDAO() {
		return (GenericDAO<Camera, Integer>) cameraDao;
	}
	
	public List<Camera> findAll () {
		List<Camera> cameras = cameraDao.findAll();
		
		return cameras;	
		
	}

	public ResultDTO addCamera(CameraDTO cameraDTO, RequestDTO requestDTO) {

		Camera camera = new Camera();

		camera.setCameraId(cameraDTO.getCameraId());


		camera.setMegapixels(cameraDTO.getMegapixels());


		camera.setType(cameraDTO.getType());


		camera.setPhoneId(cameraDTO.getPhoneId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		camera = cameraDao.save(camera);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Camera> getAllCameras(Pageable pageable) {
		return cameraDao.findAll(pageable);
	}

	public Page<Camera> getAllCameras(Specification<Camera> spec, Pageable pageable) {
		return cameraDao.findAll(spec, pageable);
	}

	public ResponseEntity<CameraPageDTO> getCameras(CameraSearchDTO cameraSearchDTO) {
	
			Integer cameraId = cameraSearchDTO.getCameraId(); 
  			String type = cameraSearchDTO.getType(); 
 			Integer phoneId = cameraSearchDTO.getPhoneId(); 
 			String sortBy = cameraSearchDTO.getSortBy();
			String sortOrder = cameraSearchDTO.getSortOrder();
			String searchQuery = cameraSearchDTO.getSearchQuery();
			Integer page = cameraSearchDTO.getPage();
			Integer size = cameraSearchDTO.getSize();

	        Specification<Camera> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cameraId, "cameraId"); 
			
			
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

		Page<Camera> cameras = this.getAllCameras(spec, pageable);
		
		//System.out.println(String.valueOf(cameras.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(cameras.getTotalPages()));
		
		List<Camera> camerasList = cameras.getContent();
		
		CameraConvertCriteriaDTO convertCriteria = new CameraConvertCriteriaDTO();
		List<CameraDTO> cameraDTOs = this.convertCamerasToCameraDTOs(camerasList,convertCriteria);
		
		CameraPageDTO cameraPageDTO = new CameraPageDTO();
		cameraPageDTO.setCameras(cameraDTOs);
		cameraPageDTO.setTotalElements(cameras.getTotalElements());
		return ResponseEntity.ok(cameraPageDTO);
	}

	public List<CameraDTO> convertCamerasToCameraDTOs(List<Camera> cameras, CameraConvertCriteriaDTO convertCriteria) {
		
		List<CameraDTO> cameraDTOs = new ArrayList<CameraDTO>();
		
		for (Camera camera : cameras) {
			cameraDTOs.add(convertCameraToCameraDTO(camera,convertCriteria));
		}
		
		return cameraDTOs;

	}
	
	public CameraDTO convertCameraToCameraDTO(Camera camera, CameraConvertCriteriaDTO convertCriteria) {
		
		CameraDTO cameraDTO = new CameraDTO();
		
		cameraDTO.setCameraId(camera.getCameraId());

	
		cameraDTO.setMegapixels(camera.getMegapixels());

	
		cameraDTO.setType(camera.getType());

	
		cameraDTO.setPhoneId(camera.getPhoneId());

	

		
		return cameraDTO;
	}

	public ResultDTO updateCamera(CameraDTO cameraDTO, RequestDTO requestDTO) {
		
		Camera camera = cameraDao.getById(cameraDTO.getCameraId());

		camera.setCameraId(ControllerUtils.setValue(camera.getCameraId(), cameraDTO.getCameraId()));

		camera.setMegapixels(ControllerUtils.setValue(camera.getMegapixels(), cameraDTO.getMegapixels()));

		camera.setType(ControllerUtils.setValue(camera.getType(), cameraDTO.getType()));

		camera.setPhoneId(ControllerUtils.setValue(camera.getPhoneId(), cameraDTO.getPhoneId()));



        camera = cameraDao.save(camera);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CameraDTO getCameraDTOById(Integer cameraId) {
	
		Camera camera = cameraDao.getById(cameraId);
			
		
		CameraConvertCriteriaDTO convertCriteria = new CameraConvertCriteriaDTO();
		return(this.convertCameraToCameraDTO(camera,convertCriteria));
	}







}

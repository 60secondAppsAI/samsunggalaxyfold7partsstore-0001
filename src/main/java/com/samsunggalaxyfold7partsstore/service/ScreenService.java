package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Screen;
import com.samsunggalaxyfold7partsstore.dto.ScreenDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenPageDTO;
import com.samsunggalaxyfold7partsstore.dto.ScreenConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ScreenService extends GenericService<Screen, Integer> {

	List<Screen> findAll();

	ResultDTO addScreen(ScreenDTO screenDTO, RequestDTO requestDTO);

	ResultDTO updateScreen(ScreenDTO screenDTO, RequestDTO requestDTO);

    Page<Screen> getAllScreens(Pageable pageable);

    Page<Screen> getAllScreens(Specification<Screen> spec, Pageable pageable);

	ResponseEntity<ScreenPageDTO> getScreens(ScreenSearchDTO screenSearchDTO);
	
	List<ScreenDTO> convertScreensToScreenDTOs(List<Screen> screens, ScreenConvertCriteriaDTO convertCriteria);

	ScreenDTO getScreenDTOById(Integer screenId);







}






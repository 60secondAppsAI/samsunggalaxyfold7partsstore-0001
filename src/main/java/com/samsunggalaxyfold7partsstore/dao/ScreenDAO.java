package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Screen;





public interface ScreenDAO extends GenericDAO<Screen, Integer> {
  
	List<Screen> findAll();
	






}



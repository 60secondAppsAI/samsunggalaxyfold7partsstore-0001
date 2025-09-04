package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Battery;





public interface BatteryDAO extends GenericDAO<Battery, Integer> {
  
	List<Battery> findAll();
	






}



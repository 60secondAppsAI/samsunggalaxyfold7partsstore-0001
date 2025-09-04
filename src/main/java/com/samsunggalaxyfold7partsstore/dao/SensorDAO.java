package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Sensor;





public interface SensorDAO extends GenericDAO<Sensor, Integer> {
  
	List<Sensor> findAll();
	






}



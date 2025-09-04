package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.OperatingSystem;





public interface OperatingSystemDAO extends GenericDAO<OperatingSystem, Integer> {
  
	List<OperatingSystem> findAll();
	






}



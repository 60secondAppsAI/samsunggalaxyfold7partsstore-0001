package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Accessory;





public interface AccessoryDAO extends GenericDAO<Accessory, Integer> {
  
	List<Accessory> findAll();
	






}



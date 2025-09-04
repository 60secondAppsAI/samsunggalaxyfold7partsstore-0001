package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Warranty;





public interface WarrantyDAO extends GenericDAO<Warranty, Integer> {
  
	List<Warranty> findAll();
	






}



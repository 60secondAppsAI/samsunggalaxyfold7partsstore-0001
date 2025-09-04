package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Supplier;





public interface SupplierDAO extends GenericDAO<Supplier, Integer> {
  
	List<Supplier> findAll();
	






}



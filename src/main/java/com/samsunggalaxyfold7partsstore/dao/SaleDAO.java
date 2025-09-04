package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Sale;





public interface SaleDAO extends GenericDAO<Sale, Integer> {
  
	List<Sale> findAll();
	






}



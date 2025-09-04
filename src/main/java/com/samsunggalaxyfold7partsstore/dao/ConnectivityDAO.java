package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Connectivity;





public interface ConnectivityDAO extends GenericDAO<Connectivity, Integer> {
  
	List<Connectivity> findAll();
	






}



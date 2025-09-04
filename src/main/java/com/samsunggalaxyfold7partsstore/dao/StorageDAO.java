package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Storage;





public interface StorageDAO extends GenericDAO<Storage, Integer> {
  
	List<Storage> findAll();
	






}



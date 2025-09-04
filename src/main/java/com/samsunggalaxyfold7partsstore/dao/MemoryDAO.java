package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Memory;





public interface MemoryDAO extends GenericDAO<Memory, Integer> {
  
	List<Memory> findAll();
	






}



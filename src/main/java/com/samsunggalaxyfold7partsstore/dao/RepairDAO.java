package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Repair;





public interface RepairDAO extends GenericDAO<Repair, Integer> {
  
	List<Repair> findAll();
	






}



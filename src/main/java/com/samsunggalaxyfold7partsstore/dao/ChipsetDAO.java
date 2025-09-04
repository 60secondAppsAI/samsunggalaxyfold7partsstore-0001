package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Chipset;





public interface ChipsetDAO extends GenericDAO<Chipset, Integer> {
  
	List<Chipset> findAll();
	






}



package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Phone;





public interface PhoneDAO extends GenericDAO<Phone, Integer> {
  
	List<Phone> findAll();
	






}



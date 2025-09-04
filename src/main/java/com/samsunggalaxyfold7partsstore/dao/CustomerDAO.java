package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Customer;





public interface CustomerDAO extends GenericDAO<Customer, Integer> {
  
	List<Customer> findAll();
	






}



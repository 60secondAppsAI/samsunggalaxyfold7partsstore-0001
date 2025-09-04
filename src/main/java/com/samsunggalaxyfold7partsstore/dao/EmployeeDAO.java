package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Employee;





public interface EmployeeDAO extends GenericDAO<Employee, Integer> {
  
	List<Employee> findAll();
	






}



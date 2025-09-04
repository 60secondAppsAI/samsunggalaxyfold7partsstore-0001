package com.samsunggalaxyfold7partsstore.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.samsunggalaxyfold7partsstore.domain.Employee;
import com.samsunggalaxyfold7partsstore.dto.EmployeeDTO;
import com.samsunggalaxyfold7partsstore.dto.EmployeeSearchDTO;
import com.samsunggalaxyfold7partsstore.dto.EmployeePageDTO;
import com.samsunggalaxyfold7partsstore.dto.EmployeeConvertCriteriaDTO;
import com.samsunggalaxyfold7partsstore.service.GenericService;
import com.samsunggalaxyfold7partsstore.dto.common.RequestDTO;
import com.samsunggalaxyfold7partsstore.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EmployeeService extends GenericService<Employee, Integer> {

	List<Employee> findAll();

	ResultDTO addEmployee(EmployeeDTO employeeDTO, RequestDTO requestDTO);

	ResultDTO updateEmployee(EmployeeDTO employeeDTO, RequestDTO requestDTO);

    Page<Employee> getAllEmployees(Pageable pageable);

    Page<Employee> getAllEmployees(Specification<Employee> spec, Pageable pageable);

	ResponseEntity<EmployeePageDTO> getEmployees(EmployeeSearchDTO employeeSearchDTO);
	
	List<EmployeeDTO> convertEmployeesToEmployeeDTOs(List<Employee> employees, EmployeeConvertCriteriaDTO convertCriteria);

	EmployeeDTO getEmployeeDTOById(Integer employeeId);







}






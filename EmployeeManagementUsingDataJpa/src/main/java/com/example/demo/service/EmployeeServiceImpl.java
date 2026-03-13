package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exceptions.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	EmployeeRepository repository;

	@Override
	public String saveEmployee(Employee employee) {
		repository.save(employee);
		return "emloyee saved successfully";
	}

	@Override
	public String updateEmployee(Employee employee) {
		repository.save(employee);
		return "emloyee updated successfully";

	}

	@Override
	public String deleteEmployee(int empId) {
		repository.deleteById(empId);
		return "emloyee deleted successfully";
	}

	@Override
	public Employee getEmployee(int empId) throws EmployeeNotFound {
		Optional<Employee> optional = repository.findById(empId);
		if(optional.isEmpty()) {
			throw new EmployeeNotFound("NO EMPLOYEE FOUND WITH GIVEN ID.......");
		}
		else {
			return optional.get();
		}  
	}

	@Override
	public List<Employee> getAllEmployee() {		
		return repository.findAll();
	}

	@Override
	public List<Employee> getEmployeeByDesg(String empDesg) {
		
		return repository.getEmployeeByDesg(empDesg);
	}

	@Override
	public List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal) {
		
		return repository.getEmployeeBetweenSal(initialSal, finalSal);
	}

	

}

package com.example.demo.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exceptions.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import lombok.AllArgsConstructor;

@RestController // @Controller + @ResponseBody
@RequestMapping("/employee")
@AllArgsConstructor
public class EmployeeController {// http://localhost:1111/employees

	EmployeeService service;

	@GetMapping("/message") // http://localhost:1234/employees/message
	public String getMessage() {
		return "leave us we are getting sleep!!!";
	}

	@PostMapping("/save") // http://localhost:1234/employees/save
	public String createEmployee(@RequestBody @Validated Employee employee) {
		return service.saveEmployee(employee);
	}

	@PutMapping("/update") // http://localhost:1234/employees/update
	public String updateEmployee(@RequestBody Employee employee) {
		return service.updateEmployee(employee);
	}

	@DeleteMapping("/delete/{id}") // http://localhost:1234/employees/delete/123
	public String removeEmployee(@PathVariable("id") int empId) {
		return service.deleteEmployee(empId);
	}

	@GetMapping("/fetch/{id}") // http://localhost:1234/employees/fetch/123
	public Employee getEmployee(@PathVariable("id") int empId) throws EmployeeNotFound {
		return service.getEmployee(empId);
	}

	@GetMapping("/fetchAll") // http://localhost:1234/employees/fetchAll
	public List<Employee> getAllEmployees() {
		return service.getAllEmployee();
	}

	@GetMapping("/fetchAllByDesg/{empDesg}") // http://localhost:1234/employees/fetchAllByDesg
	public List<Employee> getAllEmployees(@PathVariable("empDesg") String empDesg) {
		return service.getEmployeeByDesg(empDesg);
	}

	@GetMapping("/fetchAllBetween") // http://localhost:1234/employees/fetchAllBetween
	public List<Employee> getAllEmployees(@RequestParam("sal1") int intialSal, @RequestParam("sal2") int finalSal) {
		return service.getEmployeeBetweenSal(intialSal, finalSal);
	}

	@ExceptionHandler(exception = EmployeeNotFound.class)
	public void employeeNotFound() {
   
 }

}

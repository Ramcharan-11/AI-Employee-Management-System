package com.practise.Sbapp02.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practise.Sbapp02.model.Employee;
import com.practise.Sbapp02.repository.EmployeeRepository;
import com.practise.Sbapp02.service.EmployeeService;

@RestController
@RequestMapping("api/v1")
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	@PostMapping("/createEmp")
	Employee createEmp(@RequestBody Employee employee) {
		return employeeService.createemployee(employee);
	}
	@GetMapping("emplist")
	List<Employee> employeelist(){
		return employeeService.employeelist();
	}
	@GetMapping("empbyid/{id}")
	Employee employeebyid(@PathVariable Integer id) {
		return employeeService.employeebyid(id);
	}
	@GetMapping("empbylname/{lname}")
	Employee employeebylname(@PathVariable String lname) {
		return employeeService.employeebylname(lname);
		
	}
	@PutMapping("updateEmp/{id}")
	Employee updateemp(@RequestBody Employee employee,@PathVariable Integer id) {
		return employeeService.updateemp(employee,id);
	}
	@DeleteMapping("deleteEmp/{id}")
	String deleteEmp(@PathVariable Integer id) {
		employeeService.deleteEmp(id);
		return "Emploee deleted sucessful";
	}
	
	

}

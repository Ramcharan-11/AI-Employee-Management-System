package com.practise.Sbapp02.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practise.Sbapp02.model.Employee;
import com.practise.Sbapp02.repository.EmployeeRepository;
@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;
	public Employee createemployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	public List<Employee> employeelist(){
		return employeeRepository.findAll();
	}
	public Employee employeebyid(Integer id) {
		
		return employeeRepository.findById(id).orElse(null);
	}
	public Employee employeebylname(String lname) {
		return employeeRepository.findByLname(lname);
	}
	public Employee updateemp(Employee employee, Integer id) {
		Employee dbdata=employeeRepository.findById(id).orElse(null);
		dbdata.setAge(employee.getAge());
		dbdata.setCity(employee.getCity());
		dbdata.setFname(employee.getFname());
		
		dbdata.setLname(employee.getLname());
		dbdata.setSalary(employee.getSalary());
		dbdata.setState(employee.getState());
		
		return employeeRepository.save(dbdata);
	}
	public void deleteEmp(Integer id) {
		employeeRepository.deleteById(id);
		
	}

}

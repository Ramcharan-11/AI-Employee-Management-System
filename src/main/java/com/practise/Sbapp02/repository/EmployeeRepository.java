package com.practise.Sbapp02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practise.Sbapp02.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	public abstract Employee findByLname(String lname); 
		
		
	

}

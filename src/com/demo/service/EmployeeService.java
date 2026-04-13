package com.demo.service;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeService {
	boolean addNewEmployee(int ch);
	public List<Employee> getAll();
	Employee getById(int id);
	boolean deleteById(int id);
	boolean updateById(int id, double newsal);
	List<Employee> getByName(String nm);
	double CalculateNetSalary(int id);
	List<Employee> SortById();
	List<Employee> SortByName();
	List<Employee> SortBySalary();


	
    
	
	

}

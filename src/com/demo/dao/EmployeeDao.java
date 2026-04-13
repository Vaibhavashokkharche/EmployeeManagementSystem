package com.demo.dao;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeDao {
	List<Employee> sortBySalary = null;
	public boolean save(Employee e);
	public List<Employee> findAll();
	Employee finById(int id);
	public boolean removeById(int id);
	public boolean updateSalary(int id, double newsal);
	public List<Employee> findByName(String nm);
	
	public double calculateSalaryById(int id);
	public List<Employee> sortById();
	public List<Employee> sortByName();
	public List<Employee> sortBySalary();

}

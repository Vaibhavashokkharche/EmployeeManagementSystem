package com.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;
import com.demo.model.ContractEmp;
import com.demo.model.Employee;
import com.demo.model.SalaryEmp;
import com.demo.model.Vendor;

public class EmployeeServiceImpl implements EmployeeService {
	private EmployeeDao edao;

	public EmployeeServiceImpl(EmployeeDao edao) {
		super();
		
	}

	public EmployeeServiceImpl() {
		// TODO Auto-generated constructor stub
		this.edao = new EmployeeDaoImpl();
	}

	@Override
	public boolean addNewEmployee(int ch) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id = sc.nextInt();
		System.out.println("Enter name");
		String nm = sc.next();
		System.out.println("Enter mobile number");
		String mob = sc.next();
		System.out.println("Enter dept");
		String dept = sc.next();
		System.out.println("Enter desig");
		String desig = sc.next();
		Employee e=null;
		if (ch == 1) {
			System.out.println("In salary emp section");
			System.out.println("Enter salary");
			double salary = sc.nextDouble();
			System.out.println("Enter bonus");
			double bonus = sc.nextDouble();
		    e = new SalaryEmp(id, nm, mob, dept, desig, salary, bonus);
		} else if (ch == 2) {
			System.out.println("in contractemp section");
			System.out.println("Enter hrs");
			float hrs = sc.nextFloat();
			System.out.println("Enter charges");
			double charges = sc.nextDouble();
			e = new ContractEmp(id, nm, mob, dept, desig, hrs, charges);

		} else if (ch == 3) {
			System.out.println("In vendor emp section");
			System.out.println("Enter the number of emp");
			int noofemp = sc.nextInt();
			System.out.println("Enter the chargesperperson");
			double chargesperperson = sc.nextDouble();
			e = new Vendor(id, nm, mob, dept, desig, noofemp, chargesperperson);

		}

		return edao.save(e);
	}

	public  List<Employee> getAll() {
	
		return edao.findAll();
	}

	@Override
	public Employee getById(int id) {
		// TODO Auto-generated method stub
	//	System.err.println(id);
		return edao.finById(id);
	}

	@Override
	public boolean deleteById(int id) {
		// TODO Auto-generated method stub
		return edao.removeById(id);
	}

	@Override
	public boolean updateById(int id, double newsal) {
		
		return edao.updateSalary(id, newsal);
	}

	@Override
	public List<Employee> getByName(String nm) {
	
		return edao.findByName(nm);
	}


	@Override
	public double CalculateNetSalary(int id) {
		// TODO Auto-generated method stub
		return edao.calculateSalaryById(id);
	}

	@Override
	public List<Employee> SortById() {
		// TODO Auto-generated method stub
		return edao.sortById();
	}

	@Override
	public List<Employee> SortByName() {
		// TODO Auto-generated method stub
		return edao.sortByName();
	}

	@Override
	public List<Employee> SortBySalary() {
		// TODO Auto-generated method stub
		return edao.sortBySalary();
	}






	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	


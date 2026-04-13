package com.demo.test;

import java.util.List;
import com.demo.service.*;
import java.util.Scanner;
import com.demo.model.Employee;
import com.demo.service.EmployeeServiceImpl;

public class TestEmployee {

	public static void main(String[] args) {
		EmployeeService eservice = new EmployeeServiceImpl();

		int choice = 0;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("1. add new employee\n2. delete by id\n3. update salary\n4. find by id");
			System.out.print("5. display all\n6. display by name\n7. calculate net sal\n8. calculate bonus\n");
			System.out.print("9. sort by id\n10. sort by name\n11. sort by sal\n12 exit\n choice:");
			choice = sc.nextInt();

			switch (choice) {
			case 1 -> {
				System.out.println(" 1:SalaryEmp\n 2:ContractEmp\n 3:VendorEmp\n choice");
				int ch = sc.nextInt();
				boolean status = eservice.addNewEmployee(ch);
				System.out.println((status ? "Emp added Successfully" : "Employee Not added"));
			}
			case 2 -> {
				System.out.println("Enter the id ");
				int id = sc.nextInt();
				boolean status = eservice.deleteById(id);
				System.out.println(status ? "Deleted Successfully" : "Employee not deleted");

			}
			case 3 -> {
				System.out.println("Enter the id");
				int id = sc.nextInt();
				System.out.println("Enter the new salary");
				double newsal = sc.nextDouble();
				boolean status = eservice.updateById(id, newsal);
				System.out.println(status ? "Salary update Suceesfully" : "Not Found");

			}
			case 4 -> {
				System.out.println("Enter the id ");
				int id = sc.nextInt();
				Employee e = eservice.getById(id);
				if (e != null) {
					System.out.println(e);
				} else {
					System.out.println("Employee noyt founds");
				}

			}
			case 5 -> {
				List<Employee> lst = eservice.getAll();
				lst.forEach(System.out::println);
			}
			case 6 -> {
				System.out.println("enter the name");
				String nm = sc.next();
				List<Employee> lst = eservice.getByName(nm);
				if (lst != null) {
					lst.forEach(System.out::println);
				}else {
				System.out.println("No records found");
				}
			}
			case 7 -> {
				System.out.println("enter the id");
				int id = sc.nextInt();
				double sal = eservice.CalculateNetSalary(id);
				if (sal != -1) {
					System.out.println("Calcluated Salary = "+sal);
					

				}else {
					System.out.println("User for these id not exists");

				}
				
			}
			case 8 -> {
				//bonus function not in salary class
			}
			case 9 -> {
			List<Employee> lst=eservice.SortById();
			lst.forEach(System.out::println);
				
			}
			case 10 -> {
				List<Employee> lst=eservice.SortByName();
				lst.forEach(System.out::println);
			}
			case 11 -> {
				List<Employee> lst=eservice.SortBySalary();
				lst.forEach(System.out::println);
				
				
			}
			case 12 -> {
				sc.close();
				System.out.println("Thank You for Visiting... ");
			}

			default -> {
				System.out.println("Invalid Choice");
			}

			}

		} while (choice != 12);

	}

};

package com.company.department;

import com.company.employee.Employee;

public class Manager extends Employee
{
	String departmentName ;
	public Manager(int empId, String empName, double salary , String departmentName) {
		super(empId, empName, salary);
		this.departmentName = departmentName;
		
	}

	
	
	public void displayManager()
	{
		System.out.println("EmpID \t\t: "+empId);
		System.out.println("EmpName \t\t:"+empName);
		// salary is a private variable so we can not access directly we use as getter method
		System.out.println("Salary \t\t: "+getSalary());
		System.out.println("Department \t: "+departmentName);
		
	}
	
}

package com.company.employee;
/*Question 1: Employee Management System
Concepts: Packages + Protected + Inheritance + Encapsulation

Create two packages:
- com.company.employee
- com.company.department
Create these classes:

Class 1: Employee (com.company.employee)
- Declare protected int empId.
- Declare protected String empName.
- Declare private double salary.
- Create a constructor to initialize all variables.
- Create a getter for salary.
- Create a method displayEmployee().
Class 2: Manager (com.company.department)
- Inherit the Employee class.
- Create a variable departmentName.
- Access empId and empName directly.
- Access salary using its getter.
- Create a method displayManager().
Class 3: MainApp
- Create a Manager object.
- Display all employee and manager information.
Your challenge: Why can Manager access empId directly but cannot access salary directly?
*/
public class Employee
{
 protected int empId;
 protected String empName;
 private double salary;
 
 public Employee(int empId , String empName , double salary)
 {
	 this.empId    = empId;
	 this.empName  = empName;
	 this.salary   = salary;
 }
    public double getSalary()
    {
    	return salary;
    }
    
    public void displayEmployeeDetails()
    {
    	System.out.println("Emp Id   : "+empId);
    	System.out.println("Emp Name : "+empName);
    	System.out.println("Salary   : "+salary);
    	
    }
}

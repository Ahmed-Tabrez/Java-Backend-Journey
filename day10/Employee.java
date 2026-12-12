/*Q11. Retrieve employee details using a method

Create two classes: Employee and Main.
- In Employee, declare empId, empName, and department.
- Initialize all variables using a constructor.
- Create a method getEmployeeDetails() that returns the employee details.
- Call the method from Main and print the details.
*/

class Employee {
 String empId;
 String empName;
 String department;
 
 Employee(String empId , String empName , String department)
 {
   this.empId = empId;
   this.empName = empName;
   this.department = department;
 }
 
 public String getEmployeeDetails()
 {
	return "EmployeeName : "+this.empName+
	       "\nEmployee Id  : "+empId+
		   "\nDepartment   : "+department;
 }		    
} 
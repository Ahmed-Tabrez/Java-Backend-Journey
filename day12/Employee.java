/*
Q21. Update employee salary using an object reference
Create two classes: Employee and SalaryUpdater.
- In Employee, declare name and salary.
- Initialize them using a constructor.
- In SalaryUpdater, create a method increaseSalary(Employee e).
- Increase the employee's salary by 10%.
- Return the updated salary.
- Print the employee details from Main.
*/

class Employee
{
 
  String name;
  double salary;
  
  Employee(String name , double salary)
  {
   this.name = name;
   this.salary = salary;
  }
}  
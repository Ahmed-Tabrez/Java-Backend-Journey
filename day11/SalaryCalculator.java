/*Q14. Pass an object and calculate salary

Create two classes: Employee and SalaryCalculator.
- In Employee, declare basicSalary and bonus.
- Initialize them using a constructor.
- In SalaryCalculator, create a method calculateTotalSalary(Employee e).
- Retrieve both values and calculate the total salary.
- Return the result to Main.*/

class SalaryCalculator
{
  public void calculateTotalSalary(Employee e )
   {
      double totalSalary = e.basicSalary + e.bonus;
	  System.out.println("Basic Salary : "+e.basicSalary+"\nBonus \t: "+e.bonus+"\nTotal Salary : "+totalSalary );  
 }
 
} 
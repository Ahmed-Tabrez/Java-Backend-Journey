class Main
{
 public static void main(String [] args)
  {
    Employee e = new Employee(15000 , 500);
	SalaryCalculator totalCal = new SalaryCalculator();
	totalCal.calculateTotalSalary(e);
  }
}  
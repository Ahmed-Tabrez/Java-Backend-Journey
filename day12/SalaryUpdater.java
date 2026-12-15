class SalaryUpdater 
{
  double  increaseSalary(Employee e )
  {
    double increaseSalary = e.salary + (e.salary * 10) / 100;
	return increaseSalary;
  }
}  
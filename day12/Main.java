class Main
{
 public static void main(String [] args)
  {
    Employee e1 = new Employee("Tabrez " , 100000);
	System.out.println("Before updating your salary :  "+e1.salary); 
	SalaryUpdater s1 = new SalaryUpdater();
    double result = s1.increaseSalary(e1);
	System.out.println("After increaseing your salary : " +result); 
	//System.out.println(result);
  }
}  
	
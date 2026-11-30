import java.util.Scanner;

class IsNumPositiveNegativeZero {
  public static void main(String [] args) 
  {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number :");
	int num = sc.nextInt();
	
	if(num > 0 ) 
	{
	 System.out.println("number is +ve : "+num);
	}
	else if(num < 0 ) 
	{
	 System.out.println("num is -ve : " + num);
	}
	else 
	{
	 System.out.println("Num is zero : " + num);
	 }
	}
}	
	 
	
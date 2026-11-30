import java.util.Scanner;
class FindLargestOfThreeNum {
  public static void main(String [] args) {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the first number : ");
	int num1 = sc.nextInt();
	
	System.out.print("Enter the second number :");
	int num2 = sc.nextInt();
	
	System.out.print("Enter the third number : ");
	int num3 = sc.nextInt();
	
	if(num1 > num2 && num1 > num3)
	{
		 System.out.println("first number is a greastest number :"+num1);
	}
	else if (num2 > num3) 
	{
		 System.out.println("Second number is the greastest number "+num2);
	}
	else
	{
		 System.out.println("Third number is a greatest number "+num3);
	}
	
  }
}
	
	
 
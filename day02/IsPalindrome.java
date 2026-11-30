import java.util.Scanner;
class IsPalindrome 
{
  public static void main(String [] args) 
  
  {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number is : ");
	int num = sc.nextInt();
	
	int rem  = 0;
	int rev  = 0;
	int temp = num;
	
	while(num > 0)
	{
	  rem = num % 10 ;
	  rev = rev * 10 + rem;
	  num = num / 10;
	}
	
	if(temp == rev )
	{
	 System.out.println("Number is Palindrome  " + temp);
	}
	else
	{
	 System.out.println("Number is not a palindorme " + temp );
	}
	
   }
}   
	
	
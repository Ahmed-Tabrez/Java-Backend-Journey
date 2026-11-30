import java.util.Scanner;
class IsDivisibleByFiveAndEleven
{
  public static void main(String [] args) 
  {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number : ");
	int num = sc.nextInt();
	
	if((num % 11 == 0) && (num % 5 == 0)) 
   {
     System.out.println("Yes, number is divisible by 5 and 11 :  " + num);
   }
    else 
   {
     System.out.println("Not number is not divisible by 5 and 11 ");
    }
  }
}  
    
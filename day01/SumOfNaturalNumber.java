import java.util.Scanner;
class SumOfNaturalNumber {
  public static void main(String [] args) 
  {
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter n natural number: ");
  int num = sc.nextInt();
  int naturalSum = 0;
  
    for(int i = 1 ; i <= num ; i++){
	  
	  naturalSum += i;
	   
	}   
	
	System.out.println("Sum of naturalNum is : "+naturalSum);
	
   }
}   
	
	
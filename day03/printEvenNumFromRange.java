import java.util.Scanner;
class printEvenNumFromRange {
  public static void main(String [] args) 
 { 
  
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter the first num : ");
  int num1 =  sc.nextInt();
  System.out.print("Enter the second num : ");
  int num2 = sc.nextInt();
  int count = 0;
  for(int i = num1 ; i <= num2 ; i++)
  {
    if(i % 2 == 0 ) {
	  System.out.print(i +" ");
	  count++;
	  }
  }
  System.out.println("\nTotal Count : "+count);
  
  }
} 
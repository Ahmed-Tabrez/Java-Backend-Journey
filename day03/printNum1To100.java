import java.util.Scanner;
class printNum1To100 {
  public static void main(String [] args) 
  {
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter the num : ");
  int num = sc.nextInt();
  int count = 0;
  
  
  
    for(int i = 1; i <= num ; i++)
	{
	  System.out.print( i + " ");
	  count++;
	  
	}
	System.out.println("\ntotal count : "+count);
	
	}
}
	
	
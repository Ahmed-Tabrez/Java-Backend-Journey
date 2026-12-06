import java.util.Scanner;
class StoringAndPrintingValueInUsingLoop
{
    public static void main(String [] args) {  
 
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the value : ");
	int value = sc.nextInt();
	
	int numbers[] = new int[value];
	//int num1 = 34;
	for(int i = 0 ; i < numbers.length; i++)
	{
		numbers[i] = sc.nextInt();
		
	}
	
	for(int i = 0; i < numbers.length; i++)
	{
		System.out.println(numbers[i]);
	}
  }

} 
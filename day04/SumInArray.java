import java.util.Scanner;
class SumInArray {
 public static void main(String [] args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the array length : ");
	int num = sc.nextInt();
    int arr [] = new int[num];
	int sum = 0;
	for(int i = 0; i < arr.length; i++)
	{
	  arr[i] = sc.nextInt();
	}
	for(int i = 0; i < arr.length; i++)
	{ 
       sum+= arr[i];
	}
	System.out.println("Sum of the number is : "+sum);
	
  }
}	
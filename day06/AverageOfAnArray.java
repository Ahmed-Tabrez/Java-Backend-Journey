import java.util.Scanner;
class AverageOfAnArray {
 public static void main(String [] args) {
	 Scanner sc = new Scanner(System.in);
	  
	int arr[] = new int[5];
	int sum = 0;
	 for(int i = 0 ; i < 5; i++)
	{
	    arr[i] = sc.nextInt();
	}
	
	for(int i = 0 ; i < 5; i++)
	{
		sum  = sum + arr[i];
	}
	
	System.out.println("Sum of the array is : " +sum);
	System.out.println("Average of an array is : "+sum / arr.length);

  }
}
	 
	 
	  
    
    
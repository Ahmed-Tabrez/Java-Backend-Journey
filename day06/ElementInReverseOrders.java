import java.util.Scanner;
class ElementInReverseOrders {
 public static void main(String [] args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the array length : " );
	int num = sc.nextInt();

   int arr [] = new int[num];
	
	for(int i = 0; i < arr.length ; i++)
	{
		arr[i] = sc.nextInt();
	}
	
	for(int i = 0; i < arr.length ; i++)
	{
		System.out.print(arr[i]+ " \n");
	}
	
	for(int  i = arr.length - 1   ; i >= 0  ; i--)
	{
		System.out.print(arr[i]+" ");
	}
	
  }  
}
	
	
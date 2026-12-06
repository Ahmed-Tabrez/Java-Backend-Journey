import java.util.Scanner;
class FindLength {
  public static void main(String [] args)
  { 
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter the number : ");
	int numbers = sc.nextInt();
    int num [] = new int[numbers];
	               /// if we print only give the reference of an array
	System.out.println("Array length is : "+num.length);
	
  }
}	
	
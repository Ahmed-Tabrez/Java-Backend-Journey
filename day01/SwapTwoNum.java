import java.util.Scanner;

class SwapTwoNum {
   public static void main(String [] args)
{
	Scanner sc = new Scanner(System.in);
    System.out.println("Swapping of two number.......");
	System.out.print("Enter first num1 : ");
	int num1  = sc.nextInt();
	System.out.print("Enter second num2 : ");
	int num2 = sc.nextInt();
    doSwap(num1 , num2);
	

}
   public static void doSwap(int a  , int b){
   int num1 = a;
   int num2 = b;
   System.out.println("Before Swapping.... "+ num1 + "  and "+ num2 );
   
   
   int num3 = a;
   num1 = b ;
   num2 = a;
   
   System.out.println("After swapping " + num1 + " and " + num2);
   }
  
}
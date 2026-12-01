import java.util.Scanner;
class CalculatorUsingSwitch
{
  public static void main(String [] args) 
   {
     Scanner sc = new Scanner(System.in);
	 System.out.print("Please enter a character : ");
	 char  ch = sc.next().charAt(0);
	 System.out.print("Enter first number : " );
	 int num1 = sc.nextInt();
	 System.out.print("Enter first number : " );
	 int num2 = sc.nextInt();
	 
	 switch(ch) {
		
        case '+' : System.out.println("Addition :"+(num1 + num2)); break;
        case '-' : System.out.println("Multiplication : "+(num1 - num2)); break;
        case '%' : System.out.println("Remainder :"+(num1 % num2)); break;		  
        case '/' : System.out.println("Division : "+num1 / num2); break;		  
        case '*' : System.out.println("Multiplication : "+(num1 * num2)); break;
        default : System.out.println("Wrong input , please type again");		
	 }
   }
}   
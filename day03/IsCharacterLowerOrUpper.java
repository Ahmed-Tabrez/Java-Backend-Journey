import java.util.Scanner;
class IsCharacterLowerOrUpper {
  public static void main(String [] args) 
  {
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter the character ");  
  char ch  = sc.next().charAt(0);
  
  if(Character.isUpperCase(ch))
  {
   System.out.println("Your character is upper case "+ch);
  }
  else if(Character.isLowerCase(ch))
  {
   System.out.println("Your character is lower case "+ch);
   }
   else {
      System.err.println("Your input is Wrong , please type again");
	  }
	  sc.close();
	}
}	
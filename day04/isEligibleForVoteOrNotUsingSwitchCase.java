import java.util.Scanner;

class isEligibleForVoteOrNotUsingSwitchCase {
  public static void main(String [] args ) 
  
   {
     Scanner sc  = new Scanner(System.in);
	 System.out.print("Please enter your age : ");
	 int age = sc.nextInt();
	 
	 switch(age >= 18 ? 1 : 0)
	 {
		case 1: if(age >= 18){  
        System.out.println("Yes , you are eligible for vote "); break;
	   		 
	 }	
      case 0 : System.out.println("No , you are not eligible for vote "); break;
	  
	  default : System.out.println("Wrong Input");
	  
	 }
   }
}   
     		
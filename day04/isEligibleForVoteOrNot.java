import java.util.Scanner;
class isEligibleForVoteOrNot {
   public static void main(String [] args) 
   {
     Scanner sc = new Scanner(System.in);
	 System.out.print("Enter the age to check the elegibility : ");
	 int age = sc.nextInt();
	 
	 if(age >= 18) System.out.println("Yes , you are eligible for vote ");
	 else System.err.println("No you are not eligible for vote becuse your is below 18 ");
	 
	 
   } 
   
}
	 
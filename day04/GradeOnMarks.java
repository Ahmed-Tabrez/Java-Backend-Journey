import java.util.Scanner;
class GradeOnMarks {
  public static void main(String [] args) 
   {
	   
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the marks : ");
	int marks = sc.nextInt();
	
	if(marks >= 80 && marks <= 100) System.out.println("You Obtained result A Grade" );
	else if(marks >= 60 && marks <= 80) System.out.println("You Obtained result B Grade");
	else if(marks >= 50 && marks < 60) System.out.println("You Obtained result C Grade");
	else if(marks >= 25 && marks <= 45) System.out.println("You Obtained result D Grade");
	else System.out.println("You Obtained result Fail ");
	
   }
}   



	
     
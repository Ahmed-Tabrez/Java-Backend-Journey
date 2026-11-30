import java.util.Scanner;
class FindAreaOfTriangle 
{
 public static void main(String [] args ) 
  { 
    Scanner sc  = new Scanner(System.in);
    System.out.print("Enter the area base : ");
	int base = sc.nextInt();
	
	System.out.print("Enter the height : ");
	int perpendicularHeight = sc.nextInt();
	                         // if we are writing 1 / 2 give 0 because if we are diving integer / interger give integer value not decimal value 
	double AreaOfTriangle = 0.5* (base * perpendicularHeight);
	
	System.out.println("Area Of Triangle is  : "+ AreaOfTriangle);
	
	}
}	
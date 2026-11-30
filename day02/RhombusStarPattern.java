import java.util.Scanner;
class RhombusStarPattern
{
  public static void main(String [] args ) 
{
	/* 
		   ****
            ****
             ****
              ****
    */ 

   Scanner sc  = new Scanner(System.in);
   System.out.print("Enter the num : ");
   int num = sc.nextInt();
   
   for(int i = 1; i <= num ; i++)
   {
     for(int j = 1; j <= i; j++)
	 {
	   System.out.print(" ");
	 }
	 for(int j = 1; j <= num ; j++){
		  System.out.println("*");
	 }
	 System.out.println();
   }
   }
}   
     
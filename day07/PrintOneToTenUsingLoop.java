//Print numbers from 1 to 10 on a single line separated by spaces,
// but skip the number 5 using the continue statement.

class PrintOneToTenUsingLoop {
  public static void main(String [] args) 
   {
     for(int i = 1 ; i<= 10 ; i++)
	   {
		   if(i ==5){
			   continue;
		   }
		   System.out.print(i + " ");
		 
	   } 
	}
}
//Calculate and print the sum of only odd numbers between 1 and 20
// by using continue to skip even numbers.

class SumOfOddNumUsingContinue {
  public static void main(String [] args)
   {
     int sum  = 0;
     for(int i = 1; i<= 20 ;i++)
	  {
	    if(i % 2 == 0){
		 continue;
		}
		 sum += i; 
	  }
	  System.out.println("Sum of odd number : "+sum);
   }
}	  
		
		
		
		


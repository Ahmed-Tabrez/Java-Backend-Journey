class FactorialInRange
{
  public static void main(String [] args) 
  {
    
	//System.out.println("Enter first number " );
	int num1 = Integer.parseInt(args[0]);
	//System.out.println("Enter second number :");
	int num2 = Integer.parseInt(args[1]);
	
	FactorialInRange fact = new FactorialInRange();
	
	long factorialSum = fact.doFactorial(num1 , num2 );
	System.out.println(factorialSum);
	
  }
   
     public long doFactorial(int num1 , int num2) {
     int factSum = 1;
  
  
      for(int i = num1 ; i <= num2 ; i++)
     {
       factSum*=i;
     }
       return factSum;
   
   }
   
  } 
   
 /*  
    public long doFactorial(int num1) {
     int factSum = 1;
  
  
      for(int i = 1 ; i <= num1 ; i++)
     {
       factSum*=i;
     }
       return factSum;
   
   }*/

  

   
   
   
     
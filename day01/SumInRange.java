class SumInRange
{
  public static void main(String[] args)
  {
    int num1 = Integer.parseInt(args[0]);
	int num2 = Integer.parseInt(args[1]);
	
	int finalSum = doSumInRange(num1 , num2);
	System.out.println(finalSum);
	
  }
  
  public static int doSumInRange(int num1 , int num2){
   int sum = 0;
   
   for(int i = num1 ; i <= num2 ; i++){
     sum+=i; 
   }
   
   return sum;
   
  }	
}

	
	 
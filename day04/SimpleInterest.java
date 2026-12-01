class SimpleInterest 
{
  public static void main(String [] args ) 
  {
	  // if your calling that method with pass value and then 
	  //if are storing in the variable of the method and print them that value
    double result  = findSimpleInterest(5000 , 2.5 , 2);
	System.out.println("Total amount of interest : " + result);
  }	
  
  public static double findSimpleInterest(int principle , double rate , int time)
  
  {
    double totalInterestAmount = ( principle * rate * time) / 100 ;
	
	return totalInterestAmount;
  }	

}  
  
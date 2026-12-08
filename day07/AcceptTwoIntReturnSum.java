// Create a method that accepts two integers and returns their sum.
// Call this method from another class.

class AcceptTwoIntReturnSum {
   public static void main(String [] args) 
 { 
    Calculation calculation = new Calculation();
	int result = calculation.sumValue(3, 9);
	System.out.println("Sum of Two number is : "+result);
 }	

}

class Calculation {

    public static int  sumValue(int num1 , int num2){
    
	int sum = num1 + num2;
	return sum;
   }

}


     
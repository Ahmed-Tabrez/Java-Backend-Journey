//Write a Java program that reads the String[] args array from the main method and prints 
// the total number of arguments passed from the command line.

class FindArrayLengthFromCmd 
{
  public static void main(String [] args) 
   {
     String name = args[0];
	 int mobNo = Integer.parseInt(args[1]);
	 
	 System.out.print("Total Length of the array is  : "+args.length);
	 
	}
}	
	 
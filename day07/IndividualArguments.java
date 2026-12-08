//Write a Java program that iterates over all command-line arguments 
//and prints each individual argument on a new line.

class IndividualArguments {
  public static void main(String [] args) 
  {
	/* 
	 if(args[0].length == 0)
	  { 
         args = new String [] {"Tabrez " , "Man" , "Ahmed"};
	  }
	  
	  for(String arg : args)
	  {
		  System.out.println(arg);
	  }
	  */
	 int num = Integer.parseInt(args[0]);
   
    for(int i = 0 ; i <= num ; i++ )
	{
	  System.out.println(i);
	}
  }	
}	
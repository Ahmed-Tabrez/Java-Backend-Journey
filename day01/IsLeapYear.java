class IsLeapYear
{
  public static void main(String [] args){
    
  int year = Integer.parseInt(args [0]);
  
  if((year % 4 == 0 && year % 100 != 0 ) || (year % 400 == 0))
  {
    System.out.println("This is a LeapYear " + year);
  }	
  else
  {
    System.out.println("This is not a leapyear "+ year);
  }	
  
    isLeapYear(year);
  f
  } 
  
  public static int isLeapYear(int year)
  {
	  if(year % 100 != 0){
		  System.out.println("Your year is not a leapyear " +year);
		  return year;
	  }
	  else if(year % 4 == 0)
	  {
		  System.out.println("Your is a leapyear " +year);
		  return year;
	  }
	  else {
		  System.out.println("Your is a leapyear ");
		  return year;
	  }  
  }
	  
	  
	  
	  
}
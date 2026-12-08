class DifferenceBetweenReturnAndVoid
 {
   String name ;
   public static void main(String [] args)
   {
     
    DifferenceBetweenReturnAndVoid returnVoid = new DifferenceBetweenReturnAndVoid();
	returnVoid.main("Tabrez");
	System.out.println("Full Name \t: "+returnVoid.main1("Ahmed"));
	
   }
     
	public static void main(String name)
	{
	  System.out.println("Name \t\t: " + name);
	}
	
	public String main1(String name)
	{
	  name = "Ahmed "+ "Tabrez";
	 return name;
	}
		
}
	   
	  
	  
   
   
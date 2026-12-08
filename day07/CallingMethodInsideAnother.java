class CallingMethodInsideAnother {
 public static void main(String [] args) 
  {
    CallingMethodInsideAnother calling = new CallingMethodInsideAnother();
	calling.doSomething();
  }
     public static void doSomething()
    {
     createSomeThing();
	}
	
	public static void createSomeThing()
	{
	 System.out.println("This is create Some Thing Method ");
  	}
  
} 
	 
	
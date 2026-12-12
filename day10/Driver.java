class Driver
{
 public static void main(String []args)
  {
	  Product p1 = new Product();
	  System.out.println("Before Updating value :"+p1.getPrice());
	  p1.setPrice(1500);
	  
	  System.out.println("\nAfter updating value : "+p1.getPrice());
	  //System.out.println(p1.getPrice());
  }
}  
    
 
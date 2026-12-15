class Main1
 {
  public static void main(String [] args)
   {
    Product p1 = new Product("Laptop" , 450000);
	Product p2 = new Product("Mouse " , 1000);
	ProductComparator pc = new ProductComparator();
	String result = pc.comparePrice(p1,p2);
	System.out.println("More Expensive product : "+result);
	}
}	
   
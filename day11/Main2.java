class Main2
{
 public static void main(String [] args)
  {
     Product p1 = new Product("Laptop" , 44900);
	 Product p2 = new Product("Mouse" , 1000);
	 Bill b1 = new Bill();
	 
	 System.out.println("Total Price \t: "+b1.calculateTotalPriceOfBothObj(p1,p2));
	 
   }
}   
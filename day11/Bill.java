/*Q16. Pass multiple objects to another class

Create two classes: Product and Bill.
- In Product, declare productName and price.
- Initialize them using a constructor.
- In Bill, create a method that accepts two Product objects.
- Calculate the total price of both products.
- Return the total to Main
*/

class Bill {
  // here accepts two object
  double calculateTotalPriceOfBothObj(Product p1 , Product p2)
   {
      
	  System.out.println("Product 1 \t: "+p1.productName);
	  System.out.println("Product 2 \t: "+p2.productName);
	  double calculateTotalPriceOfBothObj = p1.price + p2.price;
	 
	 return calculateTotalPriceOfBothObj;
	}
}	
       
  
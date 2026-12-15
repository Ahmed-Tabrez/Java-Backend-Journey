/*
Create two classes: Product and ProductComparator.
- In Product, declare productName and price.
- Initialize them using a constructor.
- In ProductComparator, create a method comparePrice(Product p1, Product p2).
- Compare both product prices.
- Return the name of the more expensive product.
- Print the result from Main.
*/

class ProductComparator
{
  String comparePrice(Product p1 , Product p2)
  {
     if(p1.price > p2.price)
	 {
		return p1.productName;
	 }
     else 
	 {
      return p2.productName;
	 }
  }	
}  

 
		
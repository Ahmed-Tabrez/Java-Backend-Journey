/*
Create two classes: Product and ProductComparator.
- In Product, declare productName and price.
- Initialize them using a constructor.
- In ProductComparator, create a method comparePrice(Product p1, Product p2).
- Compare both product prices.
- Return the name of the more expensive product.
- Print the result from Main.
*/

class Product
{
  String productName;
  double price;
  
    Product(String productName , double price)
   {
     this.productName = productName;
	 this.price  = price;
	}
} 
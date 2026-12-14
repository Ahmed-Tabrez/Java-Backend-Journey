/*Q16. Pass multiple objects to another class

Create two classes: Product and Bill.
- In Product, declare productName and price.
- Initialize them using a constructor.
- In Bill, create a method that accepts two Product objects.
- Calculate the total price of both products.
- Return the total to Main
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
  
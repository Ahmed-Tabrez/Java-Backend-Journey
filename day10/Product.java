/*Two classes sharing and updating data

Create two classes: Product and Main.
- In Product, declare a private variable price.
- Create a setter method to update the price.
- Create a getter method to retrieve the price.
- Set the initial price to 1000.
- Update the price to 1500 from Main.
- Retrieve and print the updated price.
*/

class Product 
{
  private double price = 1000;
  
   public void setPrice(double price)
   {
    this.price = price;
   }
   
   public double getPrice()
   {
    return price;
   }
}   
   
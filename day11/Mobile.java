/*Q18. Modify an object's data through another class

Create two classes: Mobile and MobileService.
- In Mobile, declare brand and price.
- Initialize them using a constructor.
- In MobileService, create a method updateMobile(Mobile m).
- Change the mobile's price to 25000.
- Retrieve the updated price from Main.
*/

class Mobile 
{
 String brand ;
 double price ;
 Mobile(String brand , double price)
  {
    this.brand  = brand;
	this.price = price;
  }	
	
}
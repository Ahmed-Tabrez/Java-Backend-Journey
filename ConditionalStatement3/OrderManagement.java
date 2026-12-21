package com.kodewala.ConditionalStatement3;

/**
 * Q10. E-commerce Order Status

Create a class OrderManagement.

Variables:
- double orderAmount
- boolean paymentSuccessful
- boolean productAvailable
- boolean addressVerified
- boolean isPremiumMember
Conditions:
- If payment fails, order is cancelled.
- If the product is unavailable, order cannot be processed.
- If the address is not verified, order is on hold.
- If all conditions are satisfied, confirm the order.
- Premium members receive priority is
 */

public class OrderManagement
{

	double  orderAmount;
	boolean productAvaiable;
	boolean paymentSuccessful;
	boolean addVerified;
	boolean isPremiumMember;
	
	public OrderManagement(double orderAmount, boolean productAvaiable, boolean paymentSuccessful, boolean addVerified,
			boolean isPremiumMember) {
		super();
		this.orderAmount = orderAmount;
		this.productAvaiable = productAvaiable;
		this.paymentSuccessful = paymentSuccessful;
		this.addVerified = addVerified;
		this.isPremiumMember = isPremiumMember;
	
		
	if(!productAvaiable)
	{
		System.out.println("Sorry prodcut is not avaiable , we can not procees this order");
	}
	else if(!addVerified) {
		System.out.println("Please write the correct add , your address is not correct");
	}
	else if(!isPremiumMember)
	{
		System.out.println("we can not give the priority because you are not a premium member ");
	}
	else if(!paymentSuccessful)
	{
		System.out.println("You are payment is unsuccessful , you can not process your order !!! , please try agian");
	}
	else 
	{
		System.out.println("Yes , your all condition is satisfied , we can proceed your order");
	}
	
}
	
}

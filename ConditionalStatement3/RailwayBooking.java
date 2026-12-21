package com.kodewala.ConditionalStatement3;

/**
 * Q9. Railway Ticket Booking

Create a class RailwayBooking.

Variables:
- int age
- int availableSeats
- boolean paymentSuccessful
- boolean idVerified
Conditions:
- Available seats must be greater than zero.
- Payment must be successful.
- ID must be verified.
- If age is below 5, ticket is free.
- If age is 60 or above, provide a senior citizen discount.
 */

public class RailwayBooking
{
   int age;
   int availableSeats;
   boolean paymentSuccessful;
   boolean idVerified;
   
     public RailwayBooking(int age, int availableSeats, boolean paymentSuccessful, boolean idVerified)
	{
		super();
		this.age = age;
		this.availableSeats = availableSeats;
		this.paymentSuccessful = paymentSuccessful;
		this.idVerified = idVerified;
		
		 if(availableSeats < 0)
	     {
	    	System.out.println("Sorry ! Seat is not available ");
	     }
		 
		 else if(age < 5)
		 {
			 System.out.println("Invalid age");
		 }
		 
		 else if(age >= 60)
		 {
			 System.out.println("You got extra discount because you are senior citizen");
		 }
		 
		 else if(idVerified)
		 {
			 System.out.println("Your are approved , so can book the ticket");
		 }
		 else if(paymentSuccessful)
		 {
			 System.out.println("Your payment is successful , you can collect the ticket");
		 }
		 else {
			 System.out.println("Wrong input , please book again!");
		 } 	
	}
}

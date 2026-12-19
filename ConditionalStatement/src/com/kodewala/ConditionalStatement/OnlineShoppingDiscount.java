package com.kodewala.ConditionalStatement;
import java.util.Scanner;
/**
 * Part 2: Complex Questions
Q4. Online Shopping Discount

Create a class Shopping.

Variables:
- double totalAmount
- boolean isPremiumMember
- String couponCode
Conditions:
- If the customer is a premium member and amount is above ₹5,000, give 20% discount.
- If the customer is a regular member and amount is above ₹5,000, give 10% discount.
- If the customer has coupon code "SAVE15", give 15% discount.
- Otherwise, no discount.
Think carefully about which condition should execute first.
 */

public class OnlineShoppingDiscount {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		double totalAmount = 0;
		
		System.out.print("Enter amount that you have purchase amount : ");
		double amount =sc.nextDouble();
		System.out.print("Is member premium : ");
		boolean isPremiumMember = sc.nextBoolean();
		
		System.out.print("Enter your coupon code : ");
		String couponCode = sc.next();
		
		if(isPremiumMember && amount >= 5000)
		{
			totalAmount = amount +(amount * 20) / 100;
			System.out.println("You are eigible for 20% , you are a premimum customer !! "+totalAmount);
			
		}
		
		else if ("SAVE15".equals(couponCode))
		{
			totalAmount = amount +(amount * 15) / 100;
			System.out.println("You are eigible for 15% , you have coupon code !! "+totalAmount);
		}
		
		else if (amount > 5000)
		{
			totalAmount = amount + (amount * 10) / 100;
			System.out.println("You are eigible for 10%  regular customer !! "+totalAmount);
		}
		
		else
		{
			System.out.println("No discount applied "+totalAmount);
		}
		
		
		
	}

}

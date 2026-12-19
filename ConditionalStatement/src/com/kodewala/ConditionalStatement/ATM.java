package com.kodewala.ConditionalStatement;
import java.util.Scanner;
/**
 * Q3. ATM Withdrawal System

Create a class ATM.

Variables:
- double balance
- double withdrawalAmount
- boolean cardBlocked
Conditions:
- Card must not be blocked.
- Withdrawal amount must be greater than zero.
- Withdrawal amount must not exceed the balance.
- Withdrawal amount must be a multiple of 100.
Print an appropriate message for each situation.
 */

public class ATM {

	public static void main(String[] args) {
		
		Scanner sc  = new Scanner(System.in);
		System.out.print("Please enter your card , is card blocked or not ? : ");
		boolean cardBlocked = sc.nextBoolean();
		
		System.out.print("Enter your balance : ");
		double balance = sc.nextDouble();
		
		System.out.print("Enter withdrawal amount : ");
		double withdrawalAmount = sc.nextDouble();
		
		
		
		
		
		
		
	         if(cardBlocked) {
		      		System.out.println("Transaction falied :  your card is blocked");
			 }
			 else if( withdrawalAmount <= 0) {
				    System.out.println("Transaction falied : your withdrawal amount must be greater than 0  ");
			 }
			 else if ( withdrawalAmount % 100 != 0 ) 
			 {
				    System.out.println("Transaction falied , your withdrwal amount must be multiple of 100");
			 } 
			 else if(withdrawalAmount > balance)
			 {
				 System.out.println("Transaction falied , Insufficient Balance !!  ");
			 }
	     
	         else 
	         {
	        	    balance -= withdrawalAmount;
	    	        System.out.println("\nTransaction Succesfull , please collect your cash !! ");
	    	        System.out.println("Your remaining balance is "+balance);
	         }
		

	}

}

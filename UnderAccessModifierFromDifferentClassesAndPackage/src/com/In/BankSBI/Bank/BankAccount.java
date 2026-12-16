package com.In.BankSBI.Bank;

// Absolutely! Let's take a real-world Banking Management System example.
// We'll use three classes and two different packages to understand protected access outside the package.
// The scenario:
// - A bank has a parent class called BankAccount.
// - A child class called SavingsAccount inherits from BankAccount.
// - Another class called Customer tries to access the bank account information.
// We will understand where Java allows access and where it prevents access.

public class BankAccount {
	
	protected String accHolderName = "Tabrez Ahmed";
	protected double balance = 50000;
	
	protected void displayAccountDetails() {
		System.out.println("Account Holder \t: "+accHolderName);
		System.out.println("Balance \t: "+balance);
	}
	
}



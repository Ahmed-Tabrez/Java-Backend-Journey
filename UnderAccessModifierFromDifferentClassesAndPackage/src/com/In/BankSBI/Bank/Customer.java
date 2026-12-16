package com.In.BankSBI.Bank;

public class Customer {

	public static void main(String [] args)
	{
		BankAccount ba = new BankAccount();
		
		System.out.println("Bank Holder \t: " +ba.accHolderName);
		System.out.println("Balance : " +ba.balance);
		
		ba.displayAccountDetails();
		
	}
}

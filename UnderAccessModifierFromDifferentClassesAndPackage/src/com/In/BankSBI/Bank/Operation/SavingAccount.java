package com.In.BankSBI.Bank.Operation;
import com.In.BankSBI.Bank.BankAccount;

public class SavingAccount extends BankAccount 
{
	//System.out.println("Account Holder : "+accHolderName);
    public void calculateInterest()
    {
    	System.out.println("Accound Holder  : "+accHolderName);
    	System.out.println("Balance \t: "+balance);
    	
    	double interest = (balance * 0.7);
    	
    	// Updating protected variable 
    	balance = balance + interest;
    	System.out.println("\nInterest \t: "+interest);
    	
    	System.out.println("\nUpdated .... Balance "+ balance);
    	
    	displayAccountDetails();
    }

    public static void main(String [] args)
    {
    	SavingAccount sv = new SavingAccount();
    	sv.calculateInterest();
    }   
}

// Create a class BankAccount with a balance variable. Create methods for deposit, withdrawal, 
// and balance checking.
// Prevent withdrawal if the balance is insufficient.

class BankAccount {
  static double balance = 1;
  public static void main(String [] args)
   {
     System.out.println("Your total balance is : "+BankAccount.doDeposite(balance,500 ));
   }
   public static int doDeposite( double balance , double deposit)
    {
		double moneyDeposite = deposit;
	 if(balance >= 0)
     {	 
	  balance = balance + moneyDeposite;
	 }
	 else
	 {
	 System.out.println("Balance is insufficient "+balance);
	 }
	 return (int)balance;
	}
	
	public static double doWithdraw(int withdraw)
	{
	 balance = balance - withdraw;
	 return balance;
	}
}
	
	  
   
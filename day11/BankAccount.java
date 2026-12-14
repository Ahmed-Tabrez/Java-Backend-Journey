/*Q17. Retrieve values using private variables

Create two classes: BankAccount and AccountDetails.
- In BankAccount, declare private variables accountNumber and balance.
- Create getter methods for both variables.
- In AccountDetails, create a method that accepts a BankAccount object.
- Retrieve and print the account details using getters.
*/

class BankAccount 
{
 private String accNumber ;
 private double balance;
 
    public void setAccountNum(String accNumber)
	{
		this.accNumber = accNumber;
	}	
	
	public void setBalance(double balance)
	{
		this.balance = balance;
	}	
 
     String getAccNumber()
     {
       return accNumber;
     }
	 
	 double getBalance()
	 {
	  return balance;
	 }
}
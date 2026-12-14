/*Q17. Retrieve values using private variables

Create two classes: BankAccount and AccountDetails.
- In BankAccount, declare private variables accountNumber and balance.
- Create getter methods for both variables.
- In AccountDetails, create a method that accepts a BankAccount object.
- Retrieve and print the account details using getters.
*/

class BankAccountDetails
{

 public static void main(String [] args )
  {
     BankAccount c1 = new BankAccount();
	 c1.setAccountNum("64553249993");
	 c1.setBalance(4838.8393);
	 
	 System.out.println("Account Number   : "+c1.getAccNumber());
	 System.out.println("Balance \t : " +c1.getBalance());
	 
	 
  }
}	
  
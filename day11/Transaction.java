/*
Q20. Share and update data between two classes

Create two classes: Account and Transaction.
- In Account, declare a private variable balance.
- Initialize the balance using a constructor.
- Create getter and setter methods.
- In Transaction, create a method deposit(Account a, int amount).
- Retrieve the current balance, add the deposit amount, and update the balance.
- Print the updated balance from Main
*/


class Transaction 
{
    void deposite(Account a , int amount)
   {
	 System.out.println("Before Updating Balance : "+a.getBalance());
    double updateBalance = a.getBalance() + amount;
    System.out.println("Update balance \t: " +updateBalance);
   }
}   
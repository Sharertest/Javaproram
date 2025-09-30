package javaProject;

//Derived Class: SavingsAccount
class SavingsAccount extends Account {

 public SavingsAccount(double balance, double interestRate) {
     super(balance, interestRate);
 }

 @Override
 public void calculateInterest() {
     double interest = balance * interestRate / 100;
     balance += interest;
     System.out.println("Savings Account Interest added: " + interest);
 }
}
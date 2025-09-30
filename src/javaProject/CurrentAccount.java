package javaProject;

//Derived Class: CurrentAccount
class CurrentAccount extends Account {

 public CurrentAccount(double balance, double interestRate) {
     super(balance, interestRate);
 }

 @Override
 public void calculateInterest() {
     // Typically, current accounts may not earn interest
     System.out.println("No interest applied for Current Account.");
 }
}

package javaProject;

//Main Class to Test
public class BankApp {
 public static void main(String[] args) {
     Account acc1 = new SavingsAccount(10000, 5.0);
     acc1.calculateInterest();
     acc1.displayBalance();

     Account acc2 = new CurrentAccount(15000, 3.0);
     acc2.calculateInterest();
     acc2.displayBalance();
 }
}
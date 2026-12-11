/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bank;

/**
 *
 * @author Anuradha
 */
import java.util.Scanner;
abstract class BankAccount {
    
   private String accountNumber;
   private  String accountHolderName;
    private double  balance;
    
    BankAccount( String accountNumber,String accountHolderName, double balance){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }
    
    public void setAccountNumber( String accountNumber){
        this.accountNumber=  accountNumber;
    }
    
    public void setaccountHolderName(String accountHolderName ){
        this.accountHolderName=  accountHolderName;
    }
    public void setbalance(double  balance ){
        this.balance= balance;
    
}
    public String getaccountNumber(){
        return accountNumber;
    }
    public String getaccountHolderName(){
        return accountHolderName;
    }
     public double getbalance(){
        return balance;
    }
    public void  displayDetails(){
        System.out.println("Account Number:"+getaccountNumber());
        System.out.println("Account Holder Name:"+ getaccountHolderName());
        System.out.println("Account Balance:"+ getbalance());   
    }
    abstract double calculateAnnualAmount();
}
class SavingsAccount extends BankAccount{
    SavingsAccount(String accountNumber,String accountHolderName, double balance){
    super( accountNumber, accountHolderName,  balance);
    }
    private double interestRate=5;
    
    
    public void setinterestRate(double interestRate){
        this.interestRate=interestRate;
    }
    public double getinterestRate(){
        return interestRate;
    }
   @Override
   public void  displayDetails() {
       System.out.println("Account Type=Saving Account");
       System.out.println("Interest Rate=5%");
       super.displayDetails();
       
   }
    
    @Override
     double calculateAnnualAmount(){
        return (getbalance() * interestRate) / 100.0;
    }
         
         
     }
class CurrentAccount extends BankAccount {
    CurrentAccount(String accountNumber,String accountHolderName, double balance){
    super( accountNumber, accountHolderName,  balance);
    }
    private double overdraftLimit=10000 ;
    private double annualMaintanceCharge=500;
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
   public void  displayDetails() {
       System.out.println("Account Type=Current Account");
       System.out.println("OverDraft limit=10000");
       super.displayDetails();
   }
   
    @Override
     double calculateAnnualAmount(){
       return annualMaintanceCharge;
    }

       
   }
    
 class BankingManagementSystem {

    public static void displayAccountInformation(BankAccount account) {
        System.out.println("\n--- Account Information ---");
        account.displayDetails();

        double annualAmount = account.calculateAnnualAmount();
        if (account instanceof SavingsAccount) {
            System.out.printf("Annual Interest: Rs. ", annualAmount);
        } else if (account instanceof CurrentAccount) {
            System.out.printf("Annual Maintenance Charge: Rs.", annualAmount);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice (1 or 2): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid selection. Exiting application.");
            scanner.close();
            return;
        }

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String accountHolderName = scanner.nextLine();

        System.out.print("Enter Initial Deposit Amount: ");
        double initialDeposit = scanner.nextDouble();

        BankAccount account;
        if (choice == 1) {
            account = new SavingsAccount(accountNumber, accountHolderName, initialDeposit);
        } else {
            account = new CurrentAccount(accountNumber, accountHolderName, initialDeposit);
        }

        displayAccountInformation(account);

        scanner.close();
    }
}
    



package project_ATM;

import java.text.DecimalFormat;  // to help format numbers as currencry (e.g $1,000.00)
import java.util.Scanner;

public class Account {

    private int customerNumber;
    private int pinNumber;
    private double checkingBalance = 0;
    private  double savingBalance = 0;

    Scanner input = new Scanner(System.in);
    // displaying money nicely using DecimalFormat
    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");

    // SETTER methods, to allow other classes to set (change) private variables
    public int setCustomerNumber(int customerNumber){
        this.customerNumber = customerNumber;
        return customerNumber;
    }

    // GETTER methods, to allow other classes to read private variables
    public int getCustomerNumber(){
        return customerNumber;
    }

    public int setPinNumber(int pinNumber){
        this.pinNumber = pinNumber;
        return pinNumber;
    }

    public int getPinNumber(){
        return pinNumber;
    }

    public double getCheckingBalance(){
        return checkingBalance;
    }

    public double getSavingBalance(){
        return savingBalance;
    }

    // ======  BUSINESS LOGIC METHODS ========
    // These methods perform calculations on the accounts
    public double calcCheckingWithdraw(double amount){
        checkingBalance = (checkingBalance - amount); // subtracting amount from the balance
        return checkingBalance;
    }

    public double calcSavingWithdraw(double amount){
        savingBalance = (savingBalance - amount);
        return savingBalance;
    }

    public double calcCheckingDeposit(double amount){
        checkingBalance = (checkingBalance + amount);
        return checkingBalance;
    }

    public double calcSavingDeposit(double amount){
        savingBalance = (savingBalance + amount);
        return savingBalance;
    }

    // ========= USER INTERACTION METHODS ===========
    // These methods handle the conversation with the user
    public void getCheckingWithdrawInput(){
        // displaying current balance
        System.out.println("Checking Account Balance: " + moneyFormat.format(checkingBalance));
        System.out.println("Amount you want to withdraw from Checking Account: ");
        double amount = input.nextDouble();  // reading the amount user wants to withdraw

        // checking if user has enough money
        if((checkingBalance - amount ) >= 0){
            calcCheckingWithdraw(amount);
            System.out.println("New Checking Account Balance: " + moneyFormat.format((checkingBalance)));
        } else {
            System.out.println("Balance Cannot be Negative. " + "\n");
        }
    }

    public void getSavingWithdrawInput(){
        System.out.println("Saving Account Balance: " + moneyFormat.format(savingBalance));
        System.out.print("Amount you want to withdraw from saving Account: ");
        double amount = input.nextDouble();

        if((savingBalance - amount) >= 0){
            calcSavingWithdraw(amount);
            System.out.println("New saving Account Balance: " + moneyFormat.format(savingBalance));
        } else{
            System.out.println("Balance Cannot be Negative. " + "\n");
        }
    }

    public void getCheckingDepositInput(){
        System.out.println("Checking Account Balance: " + moneyFormat.format(checkingBalance));
        System.out.println("Amount you want to Deposit from Checking Account: ");
        double amount = input.nextDouble();

        if((checkingBalance + amount) >= 0){
            calcCheckingDeposit(amount);
            System.out.println("New Checking Account Balance: " + moneyFormat.format(checkingBalance));
        } else{
            System.out.println("Balance Cannot be Negative. " + "\n");
        }
    }

    public void getSavingDepositInput(){
        System.out.println("Saving Account Balance: " + moneyFormat.format(savingBalance));
        System.out.println("Amount you want to Deposit from saving Account: ");
        double amount = input.nextDouble();

        if((savingBalance + amount) >= 0){
            calcSavingDeposit(amount);
            System.out.println("New saving Account Balance: " + moneyFormat.format(savingBalance));
        } else{
            System.out.println("Balance Cannot be Negative. " + "\n");
        }
    }


}

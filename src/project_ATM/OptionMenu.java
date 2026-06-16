package project_ATM;


import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;       // HashMap is used to store key-value pairs (just like a dictionary in python)
import java.util.Scanner;

public class OptionMenu extends Account {
    Scanner menuInput = new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");

    // HashMap stores customerNumber as KEY and pinNumber as VALUE
    // <Integer, Integer> means both key & value are integers
    HashMap<Integer, Integer> data = new HashMap<Integer, Integer>();

    public void getLogin() throws IOException{
        int x = 1;
        do{
            try {
                // Hardcoded customer AccountNumber & PIN number (like a database)
                data.put(952141, 191904);    // put() adds a key-value pair
                data.put(989947, 71976);

                System.out.println("Welcome to the ATM Project");
                System.out.println("Enter your customer Number");
                setCustomerNumber(menuInput.nextInt());          // Storing entered customer number

                System.out.println("Enter your PIN Number: ");
                setPinNumber(menuInput.nextInt());
            } catch (Exception e){
                System.out.println("\n" + "Invalid Character(s). Only Numbers." + "\n");
                x = 2;                // exiting loop by making the condition false
            }

            int cn = getCustomerNumber();  // Getting the entered customer No
            int pn = getPinNumber();       // Getting the entered customer PIN

            // checking if customer number exists AND PIN matches
            // data.containsKey() checks if key exists in HashMap
            // data.get() retrieves the value (PIN) for that key
            if(data.containsKey(cn) && data.get(cn) == pn){
                getAccountType();                  // successful login showing account options
            } else {
                System.out.println("\n" + "Wrong Customer Number or Pin Number" + "\n");
            }
        } while (x == 1);
    }

    public void getAccountType(){
        System.out.println("Select the Account you want to Access: ");
        System.out.println(" Type 1 - Checking Account");
        System.out.println(" Type 2 - Saving Account");
        System.out.println(" Type 3 - Exit");

        int selection = menuInput.nextInt();

        switch (selection){
            case 1:
                getChecking();
                break;

            case 2:
                getSaving();
                break;

            case 3:
                System.out.println("Thank You for using this ATM, bye.  \n");
                break;

            default:
                System.out.println("\n" + "Invalid Choice." + "\n");
                getAccountType();    // recursive call to ask again
        }
    }

    public void getChecking(){
        System.out.println("Checking Account: ");
        System.out.println(" Type 1 - View Balance");
        System.out.println(" Type 2 - Withdraw Funds");
        System.out.println(" Type 3 - Deposit Funds");
        System.out.println(" Type 4 - Exit");
        System.out.println("Choice: ");

        int selection = menuInput.nextInt();

        switch (selection){
            case 1:
                // getCheckingBalance() comes from Account class (inherited)
                System.out.println("Checking Account Balance: " + moneyFormat.format(getCheckingBalance()));
                getAccountType();    // returning to account selection menu
                break;

            case 2:
                getCheckingWithdrawInput();  // Method from Account class
                getAccountType();
                break;

            case 3:
                getCheckingDepositInput();  // Method from Account class
                getAccountType();
                break;

            case 4:
                System.out.println("Thank you for using this ATM, bye. ");
                break;

            default:
                System.out.println("\n" + "Invalid Choice." + "\n");
                getChecking();     // Recursive call to try again
        }
    }

    public void getSaving(){
        System.out.println("Saving Account: ");
        System.out.println(" Type 1 - View Balance");
        System.out.println(" Type 2 - Withdraw Funds");
        System.out.println(" Type 3 - Deposit Funds");
        System.out.println(" Type 4 - Exit");
        System.out.println("Choice: ");

        int selection = menuInput.nextInt();

        switch (selection){
            case 1:
                System.out.println("Saving Account Balance: " + moneyFormat.format(getSavingBalance()));
                getAccountType();
                break;

            case 2:
                getSavingWithdrawInput();
                getAccountType();
                break;

            case 3:
                getSavingDepositInput();
                getAccountType();
                break;

            case 4:
                System.out.println("Thank you for using this ATM, bye. ");
                break;

            default:
                System.out.println("\n" + "Invalid Choice." + "\n");
                getSaving();
        }
    }



}

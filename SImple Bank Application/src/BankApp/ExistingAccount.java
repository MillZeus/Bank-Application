package BankApp;

import java.util.ArrayList;
import java.util.Scanner;

public class ExistingAccount{

    private final ArrayList<Account> accounts;
    private final Scanner scanner = new Scanner(System.in);

    public ExistingAccount(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }

/* 
 * the findAccount method is called and given the input as argument to find the account from the ArrayList
 * proceeds to ask for amount you wanna deposit and adds to the deposit method
 * And does same for the withdraw method
*/
    public void depositAmount() {


        Account account = findAccount();

        if(account != null) {
            
            System.out.print("Enter amount to deposit: ");
            double amount = scanner.nextDouble();
            account.deposit(amount);
        } else {
            System.out.println("Account not found \nRetype account number");
        }
    }


    public void withdrawAmount() {

        Account account = findAccount();

        if(account != null) {
            
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
        account.withdraw(amount);
        } else {
            System.out.println("Cannot verify account number \nRetype account number");
        }
    }

    // Helper method to search for account
    public Account findAccount() {
        while (true) { 
            System.out.print("Account Number: ");
            String accNum = scanner.nextLine();

            for(Account acc : accounts) {
                if(acc.getAccountNumber().equals(accNum)) {
                return acc; // Account found
                } 
            }
            System.out.println("Account no found. Try Again!\n"); // Not found    
        }
        
    }
}
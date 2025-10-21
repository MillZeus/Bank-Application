package BankApp;

import java.util.ArrayList;

public class Bank {
    public static void main(String[] args) {
        ArrayList<Account> accounts = new ArrayList<>();

        
        /**
         * Creates a new account and adds it to the accounts
         */
        // First account
        NewAccount newAcc = new NewAccount(); // New Account object
        Account account = newAcc.createAccount(); // Assign the new account creation to account object
        accounts.add(account); // Add the new account to accounts(ArrayList)
        account.profile();

        //Second account
        newAcc = new NewAccount();
        account = newAcc.createAccount();
        accounts.add(account);
        account.profile();

        // // Find Account
        ExistingAccount ExistingAcc = new ExistingAccount(accounts);
        ExistingAcc.findAccount();
    }
}
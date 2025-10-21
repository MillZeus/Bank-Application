package BankApp;


public class Account {
    private final String accountHoldername;
    private final String accountNumber;
    private double balance;
    private final int age;
    private final String gender;
    private final int telephone;
    private final String nationalID;

    public Account(String accountHolderName, String accountNumber, double balance, int age, 
                    String gender, int telephone, String nationalID) {

        this.accountHoldername = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.age = age;
        this.gender = gender;
        this.telephone = telephone;
        this.nationalID = nationalID;
    }
    
    public String getAccountHolderName() {
        return accountHoldername;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTelephone() {
        return telephone;
    }

    public int getAge() {
        return age;
    }

    public String getNationalID() {
        return nationalID;
    }

    public String getGender() {
        return gender;
    }

    public void deposit(double amount) {
         if(amount <= 0) {
                System.out.println("Deposit amount cannot be zero or less");
            } else {
                balance += amount;
                System.out.println("Deposit successful. New balance: " + balance);
            }
    }

    public void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        } else {
            System.out.println("Insuficient funds");
        }
    }

    public void profile() {
        System.out.println("\n------Account Profile------");
        System.out.println("Name: "+ accountHoldername);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public void fullProfile() {
        System.out.println("\n------Account Profile------");
        System.out.println("Name: "+ accountHoldername);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Age: " + age);
        System.out.println("Gender " + gender);
        System.out.println("Contact: " + telephone);
        System.out.println("National identification " + nationalID);
    }
}
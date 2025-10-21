package BankApp;

import java.util.Random;
import java.util.Scanner;

public class NewAccount {

    private final Scanner scanner = new Scanner(System.in);

    public Account createAccount() {


    System.out.print("Full name: ");
    String accountHolderName = scanner.nextLine().toUpperCase().trim();

    // Loops through until condition is met
    int age;
    do {
        System.out.print("Age: ");
        age = scanner.nextInt();
        scanner.nextLine();
        if(age < 18) {
            System.out.println("18+ only are allowed. Try Again!");
            }
        } while(age < 18);

    System.out.print("National Identification number: ");
    String nationalID = scanner.nextLine().toUpperCase().trim();

    String gender;
    do {
        System.out.print("Gender(M or F): ");
        gender = scanner.nextLine().toLowerCase().trim();
        if(!gender.equalsIgnoreCase("M") && !gender.equalsIgnoreCase("F")) {
            System.out.println("Invalid");
        }
    } while(!gender.equalsIgnoreCase("M") && !gender.equalsIgnoreCase("F")); 
    

    System.out.print("Contact: ");
    int telephone = scanner.nextInt();
    scanner.nextLine();

    String accountNumber = generateAccountNumber();

    double balance = 0; // Set balance to 0 before the new customer deposits
    double initialDeposit;
    do {
        System.out.print("Initial deposit(Min deposit is $20): ");
        initialDeposit = scanner.nextDouble();
        if (initialDeposit < 20) {
            System.out.println("Minimum deposit is $20");
        } else {
            balance = initialDeposit;
        }
    } while(initialDeposit < 20);
    

    // return a new Account object with the details
    return new Account(accountHolderName, accountNumber, balance, age, gender, telephone, nationalID);
    }

    /**
 * @return prefix 101 and 10 random digits
 * The StringBuilder is a mutable string container
 * The StringBuilder creates an empty buffer for characters
 *
 */

    private String generateAccountNumber() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 10; i++) {
            int digit = rand.nextInt(0, 10);
            sb.append(digit);
        }
        return "101" + sb.toString();
    }


}

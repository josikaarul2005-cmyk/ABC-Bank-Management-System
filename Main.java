
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<BankAccount> accounts = new ArrayList<>();

        int nextAccountNumber = 1001;

        loadAccounts(accounts);
        loadTransactions(accounts);

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() >= nextAccountNumber) {

                nextAccountNumber = account.getAccountNumber() + 1;
            }
        }

        int choice = 0;

        while (choice != 3) {

            System.out.println("\n================================");
            System.out.println("       WELCOME TO ABC BANK");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.println("\n--- CREATE ACCOUNT ---");

                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                System.out.print("Enter your age: ");
                int age = sc.nextInt();

                System.out.print("Enter initial deposit: ");
                double balance = sc.nextDouble();
                sc.nextLine();

                if (age >= 18 && balance >= 0) {

                    BankAccount account = new BankAccount(
                        nextAccountNumber, name, age, balance
                    );

                    accounts.add(account);

                    System.out.println("\nAccount Created Successfully!");

                    account.displayDetails();

                    nextAccountNumber++;

                    saveAccounts(accounts);
                    saveTransactions(accounts);
                }

                else {

                    System.out.println("\nInvalid age or deposit amount!");
                    System.out.println("Age must be 18 or above.");
                    System.out.println("Deposit cannot be negative.");
                }
            }

            else if (choice == 2) {

                System.out.println("\n--- LOGIN ---");

                System.out.print("Enter your account number: ");

                int loginAccountNumber = sc.nextInt();
                sc.nextLine();

                BankAccount loggedInAccount = null;

                for (BankAccount account : accounts) {

                    if (account.getAccountNumber() == loginAccountNumber) {

                        loggedInAccount = account;
                        break;
                    }
                }

                if (loggedInAccount != null) {

                    System.out.println("\nLogin Successful!");
                    System.out.println("Welcome to ABC Bank!");

                    int loginChoice = 0;

                    while (loginChoice != 5) {

                        System.out.println("\n----- ACCOUNT MENU -----");
                        System.out.println("1. Check Balance");
                        System.out.println("2. Deposit Money");
                        System.out.println("3. Withdraw Money");
                        System.out.println("4. Transaction History");
                        System.out.println("5. Logout");

                        System.out.print("Enter your choice: ");

                        loginChoice = sc.nextInt();

                        if (loginChoice == 1) {

                            loggedInAccount.checkBalance();
                        }

                        else if (loginChoice == 2) {

                            System.out.print("Enter deposit amount: ");

                            double amount = sc.nextDouble();

                            boolean success = loggedInAccount.deposit(amount);

                            if (success) {

                                saveAccounts(accounts);
                                saveTransactions(accounts);
                            }
                        }

                        else if (loginChoice == 3) {

                            System.out.print("Enter withdrawal amount: ");

                            double amount = sc.nextDouble();

                            boolean success = loggedInAccount.withdraw(amount);

                            if (success) {

                                saveAccounts(accounts);
                                saveTransactions(accounts);
                            }
                        }

                        else if (loginChoice == 4) {

                            loggedInAccount.showTransactionHistory();
                        }

                        else if (loginChoice == 5) {

                            System.out.println("Logged out successfully!");
                        }

                        else {

                            System.out.println("Invalid choice!");
                        }
                    }

                    sc.nextLine();
                }

                else {

                    System.out.println("\nAccount not found!");
                    System.out.println("Please create an account first.");
                }
            }

            else if (choice == 3) {

                System.out.println("\nThank you for visiting ABC Bank!");
            }

            else {

                System.out.println("\nInvalid choice! Please try again.");
            }

            System.out.println();
        }

        sc.close();
    }


    // SAVE ACCOUNT DETAILS
    public static void saveAccounts(ArrayList<BankAccount> accounts) {

        try {

            FileWriter writer = new FileWriter("accounts.txt");

            for (BankAccount account : accounts) {

                writer.write(
                    account.getAccountNumber() + ","
                    + account.getName() + ","
                    + account.getAge() + ","
                    + account.getBalance() + "\n"
                );
            }

            writer.close();

            System.out.println("Account data saved successfully!");

        }

        catch (IOException e) {

            System.out.println("Error saving account data!");
        }
    }


    // LOAD ACCOUNT DETAILS
    public static void loadAccounts(ArrayList<BankAccount> accounts) {

        try {

            File file = new File("accounts.txt");

            if (file.exists()) {

                Scanner fileReader = new Scanner(file);

                while (fileReader.hasNextLine()) {

                    String line = fileReader.nextLine();

                    String[] data = line.split(",");

                    int accountNumber = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    double balance = Double.parseDouble(data[3]);

                    BankAccount account = new BankAccount(
                        accountNumber, name, age, balance
                    );

                    accounts.add(account);
                }

                fileReader.close();

                System.out.println("Previous accounts loaded successfully!");
            }

            else {

                System.out.println("No previous account data found.");
            }
        }

        catch (Exception e) {

            System.out.println("Error loading account data!");
        }
    }


    // SAVE TRANSACTION HISTORY
    public static void saveTransactions(ArrayList<BankAccount> accounts) {

        try {

            FileWriter writer = new FileWriter("transactions.txt");

            for (BankAccount account : accounts) {

                for (Transaction transaction : account.getTransactions()) {

                    writer.write(
                        account.getAccountNumber() + ","
                        + transaction.getType() + ","
                        + transaction.getAmount() + ","
                        + transaction.getDateTime() + "\n"
                    );
                }
            }

            writer.close();

            System.out.println("Transaction history saved successfully!");
        }

        catch (IOException e) {

            System.out.println("Error saving transaction history!");
        }
    }


    // LOAD TRANSACTION HISTORY
    public static void loadTransactions(ArrayList<BankAccount> accounts) {

        try {

            File file = new File("transactions.txt");

            if (file.exists()) {

                Scanner fileReader = new Scanner(file);

                while (fileReader.hasNextLine()) {

                    String line = fileReader.nextLine();

                    String[] data = line.split(",", 4);

                    int accountNumber = Integer.parseInt(data[0]);

                    String type = data[1];

                    double amount = Double.parseDouble(data[2]);

                    String dateTime = data[3];

                    for (BankAccount account : accounts) {

                        if (account.getAccountNumber() == accountNumber) {

                            Transaction transaction = new Transaction(
                                type, amount, dateTime
                            );

                            account.getTransactions().add(transaction);

                            break;
                        }
                    }
                }

                fileReader.close();

                System.out.println("Previous transactions loaded successfully!");
            }

            else {

                System.out.println("No previous transaction history found.");
            }
        }

        catch (Exception e) {

            System.out.println("Error loading transaction history!");
        }
    }
}


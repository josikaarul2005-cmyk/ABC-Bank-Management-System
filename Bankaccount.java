
import java.util.ArrayList;

public class BankAccount {

    private int accountNumber;
    private String name;
    private int age;
    private double balance;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public BankAccount(int accountNumber, String name, int age, double balance) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void displayDetails() {

        System.out.println("----------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + name);
        System.out.println("Age            : " + age);
        System.out.println("Balance        : Rs. " + balance);
        System.out.println("----------------------------");
    }

    public void checkBalance() {

        System.out.println("Current Balance: Rs. " + balance);
    }

    public boolean deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            transactions.add(new Transaction("Deposit", amount));

            System.out.println("Deposit successful!");
            System.out.println("Updated Balance: Rs. " + balance);

            return true;
        }

        else {

            System.out.println("Invalid deposit amount!");

            return false;
        }
    }

    public boolean withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

            transactions.add(new Transaction("Withdrawal", amount));

            System.out.println("Withdrawal successful!");
            System.out.println("Updated Balance: Rs. " + balance);

            return true;
        }

        else {

            System.out.println("Insufficient balance or invalid amount!");

            return false;
        }
    }

    public void showTransactionHistory() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {

            System.out.println("No transactions available.");
        }

        else {

            for (int i = 0; i < transactions.size(); i++) {

                Transaction transaction = transactions.get(i);

                System.out.println("\nTransaction " + (i + 1));

                System.out.println("Type   : " + transaction.getType());

                System.out.println("Amount : Rs. " + transaction.getAmount());

                System.out.println("Date   : " + transaction.getFormattedDate());
            }
        }

        System.out.println("=======================================");
    }
}

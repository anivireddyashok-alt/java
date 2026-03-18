import java.util.ArrayList;
import java.util.Scanner;

class Account {
    int accNumber;
    String name;
    double balance;

    Account(int accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("✅ Amount deposited successfully.");
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("❌ Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("✅ Withdrawal successful.");
        }
    }

    void display() {
        System.out.println("--------------------------------");
        System.out.println("Account Number : " + accNumber);
        System.out.println("Name           : " + name);
        System.out.println("Balance        : " + balance);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Bank Management System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    accounts.add(new Account(accNo, name, balance));
                    System.out.println("✅ Account created successfully.");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    Account acc = findAccount(accounts, accNo);
                    if (acc != null) {
                        System.out.print("Enter deposit amount: ");
                        double amt = sc.nextDouble();
                        acc.deposit(amt);
                    } else {
                        System.out.println("❌ Account not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    acc = findAccount(accounts, accNo);
                    if (acc != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double amt = sc.nextDouble();
                        acc.withdraw(amt);
                    } else {
                        System.out.println("❌ Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    acc = findAccount(accounts, accNo);
                    if (acc != null) {
                        System.out.println("💰 Current Balance: " + acc.balance);
                    } else {
                        System.out.println("❌ Account not found.");
                    }
                    break;

                case 5:
                    if (accounts.isEmpty()) {
                        System.out.println("⚠ No accounts available.");
                    } else {
                        for (Account a : accounts) {
                            a.display();
                        }
                    }
                    break;

                case 6:
                    System.out.println("👋 Exiting system...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }

    // 🔎 Find account by number
    static Account findAccount(ArrayList<Account> accounts, int accNo) {
        for (Account acc : accounts) {
            if (acc.accNumber == accNo) {
                return acc;
            }
        }
        return null;
    }
}

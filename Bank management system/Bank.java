import java.util.*;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void displayDetails() {
        System.out.println("--------------------------------------------------");
        System.out.println("Account Holder Name : " + name);
        System.out.println("Account Number       : " + accountNumber);
        System.out.println("Current Balance      : ₹" + balance);
        System.out.println("--------------------------------------------------");
    }
}

public class Bank {

    static Scanner sc = new Scanner(System.in);
    static List<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        while (true) {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            choice = getValidIntInput();

            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: checkBalance(); break;
                case 5: viewAllAccounts(); break;
                case 6: 
                    System.out.println("Thank you for using the system!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
    static void createAccount() {
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        if (findAccount(accNo) != null) {
            System.out.println("Account number already exists!");
            return;
        }
        System.out.print("Enter Initial Balance: ");
        double balance = getValidDoubleInput();

        BankAccount newAcc = new BankAccount(name, accNo, balance);
        accounts.add(newAcc);

        System.out.println("Account successfully created!");
    }
    static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        System.out.print("Enter amount to deposit: ");
        double amount = getValidDoubleInput();
        if (amount <= 0) {
            System.out.println("Amount must be positive!");
            return;
        }
        acc.deposit(amount);
        System.out.println("Deposit successful!");
    }
    static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        double amount = getValidDoubleInput();

        if (amount <= 0) {
            System.out.println("Amount must be positive!");
            return;
        }

        if (!acc.withdraw(amount)) {
            System.out.println("Insufficient balance!");
            return;
        }

        System.out.println("Withdrawal successful!");
    }
    static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Current Balance: ₹" + acc.getBalance());
    }
    static void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }
        System.out.println("\n===== ALL ACCOUNT DETAILS =====");
        for (BankAccount acc : accounts) {
            acc.displayDetails();
        }
    }
    static BankAccount findAccount(String accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }
    static int getValidIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input! Enter again: ");
            }
        }
    }
    static double getValidDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid amount! Enter again: ");
            }
        }
    }
}

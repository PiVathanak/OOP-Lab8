package Lab8;

import java.util.ArrayList;
import java.util.Scanner;

class db {
    private int    id;
    private String name;
    private double balance;

    public db(int id, String name, double balance) {
        this.id      = id;
        this.name    = name;
        this.balance = balance;
    }

    public int    getId()      { return id; }
    public String getName()    { return name; }
    public double getBalance() { return balance; }

    public void setId(int id)          { this.id = id; }
    public void setName(String name)   { this.name = name; }
    public void setBalance(double bal) { this.balance = bal; }
}

public class Ex2 {

    // ── ArrayList lives in main class ─────────────────────────────────────────
    static ArrayList<db> accounts = new ArrayList<>();
    static int nextId = 000000001;

    // ── Helper: validate amount (numeric, max 2 decimal places) ──────────────
    static double parseAmount(String s) throws Exception {
        if (!s.matches("\\d+(\\.\\d{1,2})?"))
            throw new Exception("Invalid amount! Use numeric values with up to 2 decimal places (e.g. 100.34).");
        return Double.parseDouble(s);
    }

    // ── Helper: find account by ID ────────────────────────────────────────────
    static db findById(int id) throws Exception {
        for (db acc : accounts)
            if (acc.getId() == id)
                return acc;
        throw new Exception("Account ID " + String.format("%011d", id) + " not found.");
    }

    // ── 1. Account List ───────────────────────────────────────────────────────
    static void showAccountList() {
        System.out.println(":::: Account List ::::");
        if (accounts.isEmpty()) {
            System.out.println("  (No accounts yet)");
            return;
        }
        for (int i = 0; i < accounts.size(); i++) {
            db acc = accounts.get(i);
            System.out.println("No #" + (i + 1));
            System.out.println("ACC_ID: "      + String.format("%011d", acc.getId()));
            System.out.println("ACC_HOLDER: "  + acc.getName());
            System.out.println("ACC_BALANCE: " + String.format("%.2f", acc.getBalance()) + "$");
            System.out.println();
        }
    }

    // ── 2. Create Account ─────────────────────────────────────────────────────
    static void createAccount(Scanner input) throws Exception {
        System.out.println(":::: Create an Account ::::");

        System.out.print("Enter account holder name: ");
        input.nextLine();
        String name = input.nextLine().trim();
        if (name.isEmpty())
            throw new Exception("Account holder name cannot be empty.");

        System.out.print("Enter initial balance: $");
        double balance = parseAmount(input.nextLine().trim());
        if (balance < 0)
            throw new Exception("Initial balance cannot be negative.");

        db newAcc = new db(nextId++, name, balance);
        accounts.add(newAcc);   // ── add to ArrayList ──

        System.out.println("Account created successfully!");
        System.out.println("ACC_ID: "      + String.format("%011d", newAcc.getId()));
        System.out.println("ACC_HOLDER: "  + newAcc.getName());
        System.out.println("ACC_BALANCE: " + String.format("%.2f", newAcc.getBalance()) + "$");
    }

    // ── 3. Deposit ────────────────────────────────────────────────────────────
    static void deposit(Scanner input) throws Exception {
        System.out.println(":::: Deposit to an Account ::::");

        System.out.print("Enter Account ID: ");
        String idStr = input.next().trim();
        if (!idStr.matches("\\d+"))
            throw new Exception("Account ID must be numeric.");
        db acc = findById(Integer.parseInt(idStr));  // ── search ArrayList ──

        System.out.print("Enter deposit amount: $");
        double amount = parseAmount(input.next().trim());

        if (amount <= 0 || amount > 1000)
            throw new Exception("Deposit amount must be > 0$ and <= 1000$.");
        if (acc.getBalance() + amount > 100_000)
            throw new Exception("Balance would exceed the maximum limit of $100,000.");

        acc.setBalance(acc.getBalance() + amount);  // ── update via setter ──
        System.out.printf("Deposit successful! New balance: %.2f$%n", acc.getBalance());
    }

    // ── 4. Withdraw ───────────────────────────────────────────────────────────
    static void withdraw(Scanner input) throws Exception {
        System.out.println(":::: Withdraw from an Account ::::");

        System.out.print("Enter Account ID: ");
        String idStr = input.next().trim();
        if (!idStr.matches("\\d+"))
            throw new Exception("Account ID must be numeric.");
        db acc = findById(Integer.parseInt(idStr));  // ── search ArrayList ──

        System.out.print("Enter withdraw amount: $");
        double amount = parseAmount(input.next().trim());

        if (amount <= 0 || amount > 1000)
            throw new Exception("Withdraw amount must be > 0$ and <= 1000$.");
        if (acc.getBalance() - amount < 0)
            throw new Exception("Insufficient balance. Cannot fall below $0.");

        acc.setBalance(acc.getBalance() - amount);  // ── update via setter ──
        System.out.printf("Withdrawal successful! New balance: %.2f$%n", acc.getBalance());
    }

    // ── 5. Transfer ───────────────────────────────────────────────────────────
    static void transfer(Scanner input) throws Exception {
        System.out.println(":::: Transfer to Another Account ::::");

        System.out.print("Enter source Account ID     : ");
        String fromStr = input.next().trim();
        if (!fromStr.matches("\\d+"))
            throw new Exception("Account ID must be numeric.");
        db from = findById(Integer.parseInt(fromStr));  // ── search ArrayList ──

        System.out.print("Enter destination Account ID: ");
        String toStr = input.next().trim();
        if (!toStr.matches("\\d+"))
            throw new Exception("Account ID must be numeric.");
        db to = findById(Integer.parseInt(toStr));      // ── search ArrayList ──

        if (from.getId() == to.getId())
            throw new Exception("Source and destination accounts cannot be the same.");

        System.out.print("Enter transfer amount: $");
        double amount = parseAmount(input.next().trim());

        if (amount <= 0 || amount > 1000)
            throw new Exception("Transfer amount must be > 0$ and <= 1000$.");
        if (from.getBalance() - amount < 0)
            throw new Exception("Insufficient balance in source account.");
        if (to.getBalance() + amount > 100_000)
            throw new Exception("Transfer would exceed destination account maximum balance.");

        from.setBalance(from.getBalance() - amount);   // ── update via setter ──
        to.setBalance(to.getBalance()   + amount);     // ── update via setter ──

        System.out.printf("Transfer successful!%n");
        System.out.printf("From [%011d] new balance: %.2f$%n", from.getId(), from.getBalance());
        System.out.printf("To   [%011d] new balance: %.2f$%n", to.getId(),   to.getBalance());
    }

    // ── Main ──────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        do {
            System.out.println("\n:::: The Bank ::::");
            System.out.println("1.  Account List");
            System.out.println("2.  Create an account");
            System.out.println("3.  Deposit to an account");
            System.out.println("4.  Withdraw from an account");
            System.out.println("5.  Transfer to another account");
            System.out.println("6.  Quit");
            System.out.print("Choose an opt: ");

            try {
                if (!input.hasNextInt())
                    throw new Exception("Invalid option! Please enter a number (1-6).");

                int choice = input.nextInt();

                if (choice == 6) {
                    System.out.println("Goodbye!");
                    break;
                }

                switch (choice) {
                    case 1 -> showAccountList();
                    case 2 -> createAccount(input);
                    case 3 -> deposit(input);
                    case 4 -> withdraw(input);
                    case 5 -> transfer(input);
                    default -> throw new Exception("Invalid option! Please choose between 1 and 6.");
                }

            } catch (Exception e) {
                System.out.println("[ERROR] " + e.getMessage());
                input.nextLine();
            }

        } while (true);

        input.close();
    }
}
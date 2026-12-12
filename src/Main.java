import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("   BANK ACCOUNT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        boolean running = true;
        while (running) {
            showMenu();
            String choice = readLine("Choose an option: ");
            try {
                switch (choice) {
                    case "1" -> createAccount();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> transfer();
                    case "5" -> checkBalance();
                    case "6" -> transactionHistory();
                    case "7" -> bank.listAccounts();
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (BankingException e) {
                System.out.println("Transaction failed: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
            System.out.println();
        }
        System.out.println("Thank you for using the banking system.");
    }

    private static void showMenu() {
        System.out.println("1. Create account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Transfer money");
        System.out.println("5. Check balance");
        System.out.println("6. View transaction history");
        System.out.println("7. List all accounts");
        System.out.println("0. Exit");
    }

    private static void createAccount() throws BankingException {
        String name = readLine("Account holder name: ");
        String type = readLine("Account type (Savings/Current): ");
        double amount = readAmount("Opening balance: ");
        Account account = bank.createAccount(name, type, amount);
        System.out.println("Account created successfully. Account number: " + account.getAccountNumber());
    }

    private static void deposit() throws BankingException {
        Account account = bank.findAccount(readLine("Account number: "));
        account.deposit(readAmount("Amount to deposit: "));
        System.out.println("Deposit successful. New balance: ₹" + account.getBalance());
    }

    private static void withdraw() throws BankingException {
        Account account = bank.findAccount(readLine("Account number: "));
        account.withdraw(readAmount("Amount to withdraw: "));
        System.out.println("Withdrawal successful. New balance: ₹" + account.getBalance());
    }

    private static void transfer() throws BankingException {
        String from = readLine("From account number: ");
        String to = readLine("To account number: ");
        double amount = readAmount("Amount to transfer: ");
        bank.transfer(from, to, amount);
        System.out.println("Transfer successful.");
    }

    private static void checkBalance() throws BankingException {
        Account account = bank.findAccount(readLine("Account number: "));
        System.out.printf("%s (%s) - Balance: ₹%.2f%n",
                account.getHolderName(), account.getAccountNumber(), account.getBalance());
    }

    private static void transactionHistory() throws BankingException {
        Account account = bank.findAccount(readLine("Account number: "));
        System.out.println("--- Transaction History ---");
        for (String transaction : account.getTransactions()) System.out.println(transaction);
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static double readAmount(String prompt) {
        return Double.parseDouble(readLine(prompt));
    }
}

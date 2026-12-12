import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int nextAccountNumber = 1001;

    public Account createAccount(String name, String type, double openingBalance)
            throws BankingException {
        if (name == null || name.trim().isEmpty())
            throw new BankingException("Account holder name cannot be empty.");
        if (openingBalance < 0)
            throw new BankingException("Opening balance cannot be negative.");
        if (!type.equalsIgnoreCase("savings") && !type.equalsIgnoreCase("current"))
            throw new BankingException("Choose Savings or Current account.");

        if (type.equalsIgnoreCase("savings") && openingBalance < 1000)
            throw new MinimumBalanceException("Savings account requires at least ₹1000 to open.");

        String number = String.valueOf(nextAccountNumber++);
        Account account = type.equalsIgnoreCase("savings")
                ? new SavingsAccount(number, name.trim(), openingBalance)
                : new CurrentAccount(number, name.trim(), openingBalance);
        accounts.put(number, account);
        return account;
    }

    public Account findAccount(String number) throws BankingException {
        Account account = accounts.get(number);
        if (account == null) throw new BankingException("Account " + number + " was not found.");
        return account;
    }

    public void transfer(String fromNumber, String toNumber, double amount)
            throws BankingException {
        if (fromNumber.equals(toNumber))
            throw new BankingException("Source and destination accounts must be different.");
        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);

        // Validate before changing either balance, so a failed transfer is safe.
        if (amount <= 0) throw new BankingException("Transfer amount must be greater than zero.");
        if (amount > from.getBalance())
            throw new InsufficientFundsException("Insufficient balance for transfer.");
        if (from instanceof SavingsAccount && from.getBalance() - amount < 1000)
            throw new MinimumBalanceException("Transfer would break the savings minimum balance of ₹1000.");

        from.withdraw(amount);
        to.deposit(amount);
        from.recordTransferOut(amount, toNumber);
        to.recordTransferIn(amount, fromNumber);
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts have been created yet.");
            return;
        }
        for (Account a : accounts.values()) {
            System.out.printf("%s | %s | %s | Balance: ₹%.2f%n",
                    a.getAccountNumber(), a.getHolderName(), a.getAccountType(), a.getBalance());
        }
    }
}

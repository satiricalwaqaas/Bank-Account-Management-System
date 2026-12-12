import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    protected Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        addTransaction("Account opened with " + money(openingBalance));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public void deposit(double amount) throws BankingException {
        if (amount <= 0) throw new BankingException("Deposit amount must be greater than zero.");
        balance += amount;
        addTransaction("Deposited " + money(amount));
    }

    public void withdraw(double amount) throws BankingException {
        if (amount <= 0) throw new BankingException("Withdrawal amount must be greater than zero.");
        if (amount > balance) throw new InsufficientFundsException("Insufficient balance.");
        validateWithdrawal(amount);
        balance -= amount;
        addTransaction("Withdrew " + money(amount));
    }

    protected abstract void validateWithdrawal(double amount) throws BankingException;
    public abstract String getAccountType();

    public void recordTransferOut(double amount, String destination) {
        addTransaction("Transferred " + money(amount) + " to account " + destination);
    }

    public void recordTransferIn(double amount, String source) {
        addTransaction("Received " + money(amount) + " from account " + source);
    }

    public List<String> getTransactions() {
        return new ArrayList<>(transactions);
    }

    protected void addTransaction(String description) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        transactions.add(time + " | " + description);
    }

    protected String money(double amount) {
        return String.format("₹%.2f", amount);
    }
}

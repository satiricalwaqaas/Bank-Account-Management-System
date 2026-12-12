public class SavingsAccount extends Account {
    private static final double MINIMUM_BALANCE = 1000.00;

    public SavingsAccount(String number, String name, double openingBalance) {
        super(number, name, openingBalance);
    }

    @Override
    protected void validateWithdrawal(double amount) throws BankingException {
        if (getBalance() - amount < MINIMUM_BALANCE) {
            throw new MinimumBalanceException(
                "Savings account must maintain a minimum balance of ₹" + MINIMUM_BALANCE
            );
        }
    }

    @Override
    public String getAccountType() { return "Savings"; }
}

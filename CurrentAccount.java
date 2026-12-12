public class CurrentAccount extends Account {
    public CurrentAccount(String number, String name, double openingBalance) {
        super(number, name, openingBalance);
    }

    @Override
    protected void validateWithdrawal(double amount) {
        // Current account in this demo has no minimum-balance restriction.
    }

    @Override
    public String getAccountType() { return "Current"; }
}

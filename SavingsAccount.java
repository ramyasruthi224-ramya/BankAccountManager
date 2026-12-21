import java.math.BigDecimal;
public class SavingsAccount extends Account {
    public static final BigDecimal MIN_BALANCE = new BigDecimal("1000.00");
    public SavingsAccount(String num, String owner, BigDecimal bal) { super(num, owner, bal); }

    @Override
    public void withdraw(BigDecimal amount) throws InsufficientFundsException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be positive");
        if (getBalance().subtract(amount).compareTo(MIN_BALANCE) < 0)
            throw new InsufficientFundsException("Savings must keep min 1000");
        setBalance(getBalance().subtract(amount));
        addTransaction("WITHDRAW", amount);
    }

    public void applyInterest() {
        BigDecimal interest = getBalance().multiply(new BigDecimal("0.04"));
        setBalance(getBalance().add(interest));
        addTransaction("INTEREST", interest);
    }
}
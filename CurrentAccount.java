import java.math.BigDecimal;
public class CurrentAccount extends Account {
    public static final BigDecimal OVERDRAFT_LIMIT = new BigDecimal("-10000.00");
    public CurrentAccount(String num, String owner, BigDecimal bal) { super(num, owner, bal); }

    @Override
    public void withdraw(BigDecimal amount) throws InsufficientFundsException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be positive");
        if (getBalance().subtract(amount).compareTo(OVERDRAFT_LIMIT) < 0)
            throw new InsufficientFundsException("Overdraft limit exceeded");
        setBalance(getBalance().subtract(amount));
        addTransaction("WITHDRAW", amount);
    }
}
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private String owner;
    private BigDecimal balance;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String owner, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
        addTransaction("OPEN", balance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public BigDecimal getBalance() { return balance; }
    public List<Transaction> getTransactions() { return transactions; }

    protected void setBalance(BigDecimal b) { this.balance = b; }
    protected void addTransaction(String type, BigDecimal amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be positive");
        balance = balance.add(amount);
        addTransaction("DEPOSIT", amount);
    }

    public abstract void withdraw(BigDecimal amount) throws InsufficientFundsException;

    public void transferTo(Account target, BigDecimal amount) throws InsufficientFundsException {
        BigDecimal oldBalance = this.balance;
        int oldSize = this.transactions.size();
        try {
            this.withdraw(amount);
            target.deposit(amount);
        } catch (Exception e) {
            this.balance = oldBalance;
            while (this.transactions.size() > oldSize) this.transactions.remove(this.transactions.size()-1);
            throw e;
        }
    }

    public void printStatement() {
        System.out.println("Statement for " + owner + " (" + accountNumber + ")");
        for (Transaction t : transactions) System.out.println(t);
        System.out.println("Balance: " + balance);
    }
}
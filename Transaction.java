import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Transaction {
    private LocalDateTime date;
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter) {
        this.date = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }
    public String getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public LocalDateTime getDate() { return date; }
    public String toString() { return date + " | " + type + " | " + amount + " | Balance: " + balanceAfter; }
}
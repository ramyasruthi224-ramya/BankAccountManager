import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

public class AccountTest {
    @Test void depositIncreasesBalanceAndHistory() {
        SavingsAccount a = new SavingsAccount("S1","A", new BigDecimal("5000"));
        a.deposit(new BigDecimal("2000"));
        assertEquals(new BigDecimal("7000.00"), a.getBalance());
        assertEquals(2, a.getTransactions().size());
    }
    @Test void withdrawBelowMinimumIsRefused() {
        SavingsAccount a = new SavingsAccount("S1","A", new BigDecimal("7000"));
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(new BigDecimal("6500")));
        assertEquals(new BigDecimal("7000"), a.getBalance());
        assertEquals(1, a.getTransactions().size());
    }
    @Test void withdrawToExactlyMinimumIsAllowed() throws Exception {
        SavingsAccount a = new SavingsAccount("S1","A", new BigDecimal("7000"));
        a.withdraw(new BigDecimal("6000"));
        assertEquals(new BigDecimal("1000.00"), a.getBalance());
    }
    @Test void currentOverdraftIsAllowed() throws Exception {
        CurrentAccount c = new CurrentAccount("C1","B", new BigDecimal("2000"));
        c.withdraw(new BigDecimal("11000"));
        assertEquals(new BigDecimal("-9000.00"), c.getBalance());
    }
    @Test void withdrawBeyondOverdraftIsRefused() throws Exception {
        CurrentAccount c = new CurrentAccount("C1","B", new BigDecimal("2000"));
        c.withdraw(new BigDecimal("11000"));
        assertThrows(InsufficientFundsException.class, () -> c.withdraw(new BigDecimal("1500")));
        assertEquals(new BigDecimal("-9000.00"), c.getBalance());
    }
    @Test void depositToNegativeCurrentAccount() throws Exception {
        CurrentAccount c = new CurrentAccount("C1","B", new BigDecimal("2000"));
        c.withdraw(new BigDecimal("11000"));
        c.deposit(new BigDecimal("9500"));
        assertEquals(new BigDecimal("500.00"), c.getBalance());
    }
    @Test void transferBetweenAccountsWorks() throws Exception {
        SavingsAccount s = new SavingsAccount("S2","A", new BigDecimal("10000"));
        CurrentAccount c = new CurrentAccount("C2","B", new BigDecimal("2000"));
        s.transferTo(c, new BigDecimal("3000"));
        assertEquals(new BigDecimal("7000.00"), s.getBalance());
        assertEquals(new BigDecimal("5000.00"), c.getBalance());
    }
    @Test void transferBelowMinimumIsRefused() {
        SavingsAccount s = new SavingsAccount("S3","A", new BigDecimal("2000"));
        CurrentAccount c = new CurrentAccount("C3","B", new BigDecimal("0"));
        assertThrows(InsufficientFundsException.class, () -> s.transferTo(c, new BigDecimal("1000")));
        assertEquals(new BigDecimal("2000"), s.getBalance());
        assertEquals(new BigDecimal("0"), c.getBalance());
        assertEquals(1, s.getTransactions().size());
        assertEquals(1, c.getTransactions().size());
    }
    @Test void depositZeroOrNegativeIsRefused() {
        SavingsAccount a = new SavingsAccount("S1","A", new BigDecimal("5000"));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(new BigDecimal("-50")));
    }
    @Test void applyInterestAddsFourPercent() {
        SavingsAccount a = new SavingsAccount("S1","A", new BigDecimal("10000"));
        a.applyInterest();
        assertEquals(new BigDecimal("10400.00"), a.getBalance());
    }
}
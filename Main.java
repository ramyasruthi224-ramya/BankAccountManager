import java.math.BigDecimal;
import java.util.*;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Account> accounts = new ArrayList<>();

    static Account find(String num) {
        for (Account a : accounts) if (a.getAccountNumber().equals(num)) return a;
        return null;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANK ACCOUNT SYSTEM =====");
            System.out.println("1.Open Account 2.Deposit 3.Withdraw 4.Transfer 5.Statement 6.Apply Interest 7.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt(); sc.nextLine();
            try {
                if (ch == 7) break;
                if (ch == 1) {
                    System.out.print("Account No: "); String num = sc.nextLine();
                    System.out.print("Holder Name: "); String name = sc.nextLine();
                    System.out.print("Initial Balance: "); BigDecimal bal = new BigDecimal(sc.nextLine());
                    System.out.print("Type (1.Savings 2.Current): "); int t = sc.nextInt(); sc.nextLine();
                    Account a = (t == 1) ? new SavingsAccount(num, name, bal) : new CurrentAccount(num, name, bal);
                    accounts.add(a); System.out.println("Account Opened!");
                } else if (ch == 2) {
                    System.out.print("Account No: "); Account a = find(sc.nextLine());
                    System.out.print("Amount: "); a.deposit(new BigDecimal(sc.nextLine()));
                    System.out.println("Balance: " + a.getBalance());
                } else if (ch == 3) {
                    System.out.print("Account No: "); Account a = find(sc.nextLine());
                    System.out.print("Amount: "); a.withdraw(new BigDecimal(sc.nextLine()));
                    System.out.println("Balance: " + a.getBalance());
                } else if (ch == 4) {
                    System.out.print("From: "); Account f = find(sc.nextLine());
                    System.out.print("To: "); Account t2 = find(sc.nextLine());
                    System.out.print("Amount: "); f.transferTo(t2, new BigDecimal(sc.nextLine()));
                    System.out.println("Transfer Done!");
                } else if (ch == 5) {
                    System.out.print("Account No: "); find(sc.nextLine()).printStatement();
                } else if (ch == 6) {
                    System.out.print("Account No: "); Account a = find(sc.nextLine());
                    if (a instanceof SavingsAccount) ((SavingsAccount) a).applyInterest();
                    System.out.println("Balance: " + a.getBalance());
                }
            } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        }
    }
}
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private int cbu;
    private double balance;
    private Client client;
    private AccountType type;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(int cbu, double balance, Client client, AccountType type) {
        this.cbu = cbu;
        this.balance = balance;
        this.client = client;
        this.type = type;
    }

    public AccountType getType() {
        return type;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getTransactionHistory() {
        String history = "";
        for (Transaction transaction : transactions) {
            history = history + transaction.toString() + "\n";
        }
        return history;
    }

    public abstract void deposit();
    public abstract void deposit(double amount, LocalDateTime date);

    public abstract void withdraw();
    public abstract void withdraw(double amount, LocalDateTime date);

    public abstract void transfer();
    public abstract void transfer(int cbu, double amount, LocalDateTime date);

    public int getCbu() {
        return cbu;
    }

    public void setCbu(int cbu) {
        this.cbu = cbu;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "     Account " + type + "{" +
                "cbu=" + cbu +
                ", balance=" + balance +
                "}\n";
    }

}

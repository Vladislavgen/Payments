import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private LocalDateTime date;
    private double amount;
    private TransactionType type;
    private String comment;
    private Account account;

    public Transaction(double amount, TransactionType type, String comment, Account account) {
        this.date = LocalDateTime.now();
        this.amount = amount;
        this.type = type;
        this.comment = comment;
        this.account = account;
    }

    public Transaction(LocalDateTime date, double amount, TransactionType type, String comment, Account account) {
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.comment = comment;
        this.account = account;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getInfo(){
        return "             Transaction{" +
                "date=" + date.getDayOfMonth() + "/" + date.getMonthValue() + "/" + date.getYear() + " " + date.getHour() + ":" + date.getMinute() + ":" + date.getSecond() +
                ", amount=" + amount +
                ", " + type + " " + comment  +
                "} Client: " + account.getClient().getName()+ ", CBU: " + account.getCbu() + "\n";

    }

    @Override
    public String toString() {
        return "             Transaction{" +
                "date=" + date.getDayOfMonth() + "/" + date.getMonthValue() + "/" + date.getYear() + " " + date.getHour() + ":" + date.getMinute() + ":" + date.getSecond() +
                ", amount=" + amount +
                ", " + type + " " + comment  +
                "}\n";
    }

    public String toHTML() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedDate = date.format(formatter);
        String color = type == TransactionType.DEPOSIT ? "green" :
                      type == TransactionType.WITHDRAWAL ? "red" : "blue";

        return String.format(
            "<div class='transaction' style='margin-left: 20px; padding: 5px; border-left: 3px solid %s;'>" +
            "<strong>%s</strong> of <span style='color: %s; font-weight: bold;'>%.2f</span> " +
            "<span style='color: #666;'>%s</span> " +
            "<span style='font-size: 0.9em; color: #999;'>[%s]</span>" +
            "</div>",
            color, type, color, amount, comment, formattedDate
        );
    }
}

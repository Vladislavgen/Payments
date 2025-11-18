import javax.swing.*;
import java.time.LocalDateTime;

public class Savings extends Account {
    private int interest;
    private double minDeposit;

    public Savings(int cbu, double balance, Client client, int interest, double minDeposit) {

        super(cbu, balance, client, AccountType.SAVINGS);
        this.interest = interest;
        this.minDeposit = minDeposit;

    }


    @Override
    public void deposit() {
        double amount = HelperFunctions.askPositiveNumber("Enter amount to deposit:");
        if (amount == -1) return;

        if (amount >= this.minDeposit) {
            setBalance(getBalance() + amount);

            TransactionType transactionType = TransactionType.DEPOSIT;
            String comment = "success";
            Transaction transaction = new Transaction(amount, transactionType, comment, this);
            this.getTransactions().add(transaction);

            JOptionPane.showMessageDialog(null, "You deposited " + amount + " successfully");

        } else JOptionPane.showMessageDialog(null, "Min Deposit is " + minDeposit);
    }

    @Override
    public void deposit(double amount, LocalDateTime date) {
        if (amount >= this.minDeposit) {
            setBalance(getBalance() + amount);

            TransactionType transactionType = TransactionType.DEPOSIT;
            String comment = "success";
            Transaction transaction = new Transaction(date, amount, transactionType, comment, this);
            this.getTransactions().add(transaction);

        } else JOptionPane.showMessageDialog(null, "Min Deposit is " + minDeposit);
    }

    @Override
    public void withdraw() {
        double amount = HelperFunctions.askPositiveDouble("Enter amount to withdraw:");
        if (amount == -1) return;

        double interestAmount = amount * interest / 100;
        if (amount + interestAmount <= getBalance()) {

            setBalance(getBalance() - amount - interestAmount);

            TransactionType transactionType = TransactionType.WITHDRAWAL;
            String comment = "interest -" + interestAmount;
            Transaction transaction = new Transaction(amount, transactionType, comment, this);
            this.getTransactions().add(transaction);

            JOptionPane.showMessageDialog(null, "You withdrew " + amount + " successfully. You also paid interest: " + interestAmount);

        } else JOptionPane.showMessageDialog(null, "Insufficient balance to withdraw");
    }

    @Override
    public void withdraw(double amount, LocalDateTime date) {
        double interestAmount = amount * interest / 100;
        if (amount + interestAmount <= getBalance()) {

            setBalance(getBalance() - amount - interestAmount);

            TransactionType transactionType = TransactionType.WITHDRAWAL;
            String comment = "interest -" + interestAmount;
            Transaction transaction = new Transaction(date, amount, transactionType, comment, this);
            this.getTransactions().add(transaction);

        } else JOptionPane.showMessageDialog(null, "Insufficient balance to withdraw");
    }

    @Override
    public void transfer() {
        int cbu = HelperFunctions.askPositiveNumber("Enter destination CBU:");
        if (cbu == -1) return;
        //check if this CBU exists in bank
        if (this.getClient().getBank().searchCBU(cbu)) {
            if (cbu == this.getCbu()) {
                JOptionPane.showMessageDialog(null, "You cannot transfer to same CBU");
                return;
            }
            double amount = HelperFunctions.askPositiveDouble("Enter amount to transfer:");
            if (amount == -1) return;

            double interestAmount = amount * interest / 100;
            if (amount + interestAmount <= this.getBalance()) {

                Account destinationAccount = this.getClient().getBank().getAccountByCBU(cbu);
                this.setBalance(getBalance() - amount - interestAmount);
                TransactionType transactionType = TransactionType.TRANSFER;
                String comment = "to " + destinationAccount.getClient().getName() + "(CBU: " + cbu + ") interest -" + interestAmount;
                Transaction transaction = new Transaction(amount, transactionType, comment, this);
                this.getTransactions().add(transaction);

                destinationAccount.setBalance(destinationAccount.getBalance() + amount);
                comment = "from " + this.getClient().getName() + "(CBU: " + this.getCbu() + ")";
                transaction = new Transaction(amount, transactionType, comment, destinationAccount);
                destinationAccount.getTransactions().add(transaction);

                JOptionPane.showMessageDialog(null, "You transferred " + amount + " successfully. You also paid interest: " + interestAmount);

            } else JOptionPane.showMessageDialog(null, "Insufficient balance to transfer");
        } else JOptionPane.showMessageDialog(null, "CBU does not exist");

    }

    @Override
    public void transfer(int cbu, double amount, LocalDateTime date) {
        if (this.getClient().getBank().searchCBU(cbu)) {

            if (cbu == this.getCbu()) {
                JOptionPane.showMessageDialog(null, "You cannot transfer to same CBU");
                return;
            }

            double interestAmount = amount * interest / 100;
            if (amount + interestAmount <= this.getBalance()) {

                Account destinationAccount = this.getClient().getBank().getAccountByCBU(cbu);
                this.setBalance(getBalance() - amount - interestAmount);
                TransactionType transactionType = TransactionType.TRANSFER;
                String comment = "to " + destinationAccount.getClient().getName() + "(CBU: " + cbu + ") interest -" + interestAmount;
                Transaction transaction = new Transaction(date, amount, transactionType, comment, this);
                this.getTransactions().add(transaction);

                destinationAccount.setBalance(destinationAccount.getBalance() + amount);
                comment = "from " + this.getClient().getName() + "(CBU: " + this.getCbu() + ")";
                transaction = new Transaction(date, amount, transactionType, comment, destinationAccount);
                destinationAccount.getTransactions().add(transaction);

            } else JOptionPane.showMessageDialog(null, "Insufficient balance to transfer");
        } else JOptionPane.showMessageDialog(null, "CBU does not exist");
    }


}

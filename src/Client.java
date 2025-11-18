import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Client {
    private String name;
    private int dni;
    private Bank bank;
    private List<Account> accounts  = new ArrayList<>();

    public Client(String name, int dni, Bank bank) {
        this.name = name;
        this.dni = dni;
        this.bank = bank;
    }

    public static void operateAccounts(Bank bank){

        if (bank.getClients().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No clients");
            return;
        }

        int clientId = JOptionPane.showOptionDialog(null, "Who are you?", null,
                0, 0, null, bank.getClients().toArray(), 0);

        if (clientId == -1) return;
        Client client = bank.getClients().get(clientId);

        if (client.getAccounts().isEmpty()) {
            JOptionPane.showMessageDialog(null, "You don't have accounts");
            return;
        }

        int accountId = 0;
        do{
            accountId = JOptionPane.showOptionDialog(null, "Choose account", null,
                    0, 0, null, client.getAccounts().toArray(), 0);

            if (accountId == -1) return;

            Account account = client.getAccounts().get(accountId);

            int operationId = 0;
            do {
                operationId = JOptionPane.showOptionDialog(null, "Choose operation", null,
                        0, 0, null, ClientOperation.values(), 0);
                switch (operationId) {
                    case 0:
                        JOptionPane.showMessageDialog(null,"Your balance is " + account.getBalance());
                        break;
                    case 1:
                        JOptionPane.showMessageDialog(null,"Account history "+ account+ " \n" + account.getTransactionHistory());
                        break;
                    case 2:
                        account.deposit();
                        break;
                    case 3:
                        account.withdraw();
                        break;
                    case 4:
                        account.transfer();
                        break;
                }
            } while (operationId != -1);

        }while (true);

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    @Override
    public String toString() {
        return "Client{" +
                "name='" + name + '\'' +
                ", dni=" + dni +
                "}\n";
    }
}

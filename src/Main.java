import javax.swing.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank("Virtual Bank");

        // fillData(bank);

        String[] options = {"Register client", "Search client", "Modify client",
                "Create account", "General report", "for clients"};

        ImageIcon icon = new ImageIcon("res/payment.png");
        int option = 0;
        do {
            option = JOptionPane.showOptionDialog(null, bank.generalReport(), null,
                    0, 0, icon, options, 0);
            switch (option) {
                case 0:
                    bank.registerClient();
                    break;
                case 1:
                    bank.searchClient();
                    break;
                case 2:
                    bank.modifyClient();
                    break;
                case 3:
                    bank.createAccount();
                    break;
                case 4:
                    bank.generalReportClientsAccounts();
                    break;
                case 5:
                    Client.operateAccounts(bank);
                    break;
            }
        } while (option != -1);


    }

    // private static void fillData(Bank bank) {
    //     Client client = new Client("Alexandro", 44569876, bank);
    //     Client client1 = new Client("Marcus", 67891234, bank);

    //     bank.getClients().add(client);
    //     bank.getClients().add(client1);

    //     Savings account = (Savings) bank.createAccount(AccountType.SAVINGS, 321, client);
    //     Checking account1 = (Checking) bank.createAccount(AccountType.CHECKING,123, client1);

    //     account.deposit(10000, LocalDateTime.of(2025, 11, 12, 10, 30));
    //     account1.deposit(5500, LocalDateTime.of(2025, 11, 12, 11, 30));
    //     account.deposit(2000, LocalDateTime.of(2025, 11, 13, 10, 30));
    //     account1.deposit(2300, LocalDateTime.of(2025, 11, 13, 10, 33));
    //     account1.withdraw(550, LocalDateTime.of(2025, 11, 13, 11, 22));
    //     account.deposit(3300, LocalDateTime.of(2025, 11, 13, 11, 30));
    //     account.deposit(1000, LocalDateTime.of(2025, 11, 13, 11, 55));
    //     account.withdraw(400, LocalDateTime.of(2025, 11, 14, 11, 56));
    //     account.transfer(123, 250, LocalDateTime.of(2025, 11, 14, 12, 11));
    //     account1.transfer(321, 770, LocalDateTime.of(2025, 11, 15, 22, 1));
    //     account1.deposit(360, LocalDateTime.of(2025, 11, 15, 12, 22));
    //     account1.deposit(900, LocalDateTime.of(2025, 11, 16, 14, 11));

    // }
}

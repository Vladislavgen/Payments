import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String name;

    private List<Client> clients = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public void registerClient() {
        String name = HelperFunctions.askNonEmptyString("Enter client name: ");
        if (name == null) return;
        int dni = HelperFunctions.askPositiveNumber("Enter DNI: ");
        if (dni == -1) return;

        Client client = new Client(name, dni, this);
        clients.add(client);

    }

    public void modifyClient() {

        if (clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No clients");
            return;
        }

        int clientId = JOptionPane.showOptionDialog(null, "Choose client", null,
                0, 0, null, clients.toArray(), 0);

        if (clientId == -1) return;

        Client client = clients.get(clientId);

        int modClient = JOptionPane.showOptionDialog(null, "What do you want to modify? in client " + client.getName(), null,
                0, 0, null, ModifyClient.values(), 0);

        if (modClient == -1) return;

        if (ModifyClient.values()[modClient] == ModifyClient.DNI) {
            int dni = HelperFunctions.askPositiveNumber("Enter new DNI: ");
            if (dni == -1) return;
            client.setDni(dni);
            JOptionPane.showMessageDialog(null, "DNI corrected");
        }
        if (ModifyClient.values()[modClient] == ModifyClient.NAME) {
            String name = HelperFunctions.askNonEmptyString("Enter new client name: ");
            if (name == null) return;
            client.setName(name);
            JOptionPane.showMessageDialog(null, "Name corrected");
        }

    }

    public void searchClient() {

        if (clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No clients");
            return;
        }

        int modClient = JOptionPane.showOptionDialog(null, "Choose parameter to search client ", null,
                0, 0, null, ModifyClient.values(), 0);

        if (modClient == -1) return;

        if (ModifyClient.values()[modClient] == ModifyClient.DNI) {

            int dni = HelperFunctions.askPositiveNumber("Enter DNI: ");

            if (dni == -1) return;

            for (Client client : clients) {
                if (client.getDni() == dni) {
                    JOptionPane.showMessageDialog(null, "Found  " + client);
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Client not found");
        }

        if (ModifyClient.values()[modClient] == ModifyClient.NAME) {

            String name = HelperFunctions.askNonEmptyString("Enter client name: ");

            if (name == null) return;

            for (Client client : clients) {
                if (client.getName().equals(name)) {
                    JOptionPane.showMessageDialog(null, "Found  " + client);
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Client not found");
        }

    }

    public void createAccount() {

        if (clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "First create client");
            return;
        }

        int accountTypeId = JOptionPane.showOptionDialog(null, "Choose account type ", null,
                0, 0, null, AccountType.values(), 0);

        if (accountTypeId == -1) return;

        int cbu = HelperFunctions.askPositiveNumber("Enter CBU for new account:");

        if (cbu == -1) return;

        if (searchCBU(cbu)) {

            JOptionPane.showMessageDialog(null, "CBU already exists");

        } else {

            int clientId = JOptionPane.showOptionDialog(null, "Choose client to associate this account ", null,
                    0, 0, null, clients.toArray(), 0);

            if (clientId == -1) return;

            Client client = clients.get(clientId);

            if (AccountType.values()[accountTypeId] == AccountType.SAVINGS) {
                Savings account = new Savings(cbu, 0, client, 10, 1000);
                client.getAccounts().add(account);
                JOptionPane.showMessageDialog(null, "Account registered successfully");
            }

            if (AccountType.values()[accountTypeId] == AccountType.CHECKING) {
                Checking account = new Checking(cbu, 0, client);
                client.getAccounts().add(account);
                JOptionPane.showMessageDialog(null, "Account registered successfully");
            }

        }

    }

    public Object createAccount(AccountType accountType, int cbu, Client client) {

        if (searchCBU(cbu)) {

            JOptionPane.showMessageDialog(null, "CBU already exists");

        } else {

            if (accountType == AccountType.SAVINGS) {
                Savings account = new Savings(cbu, 0, client, 10, 1000);
                client.getAccounts().add(account);
                return account;
            }

            if (accountType == AccountType.CHECKING) {
                Checking account = new Checking(cbu, 0, client);
                client.getAccounts().add(account);
                return account;
            }

        }
        return null;

    }

    public void generalReportClientsAccounts() {

        String[] options = {"report by Client", "report by Date", "report by Client and Date"};

        ImageIcon icon = new ImageIcon("res/report.png");
        int option = 0;
        String report = "";
        do {
            option = JOptionPane.showOptionDialog(null, report, null,
                    0, 0, icon, options, 0);
            switch (option) {
                case 0:
                    report = reportByClient();
                    break;
                case 1:
                    report = reportByDate();
                    break;
                case 2:
                    report = reportByClientDate();
                    break;
            }
        } while (option != -1);

    }

    private String reportByClientDate() {
        if (clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No clients");
            return null;
        }
        Client client = (Client) HelperFunctions.chooseObjectFromList(clients);
        if (client == null) return null;

        LocalDate dateFrom = HelperFunctions.askDateLessOrEqualNow("Enter date From");
        if (dateFrom == null) return null;

        LocalDate dateTo = HelperFunctions.askDateGreaterOrEqualOtherDate(dateFrom, "Enter date To");
        if (dateTo == null) return null;

        String report = reportByClientDate(client, dateFrom, dateTo);

        return report;
    }

    private String reportByClientDate(Client client, LocalDate dateFrom, LocalDate dateTo) {

        String report = "";

        List<Transaction> transactions = getClientTransactions(client);

        sortTransactions(transactions);

        for (Transaction transaction : transactions) {
            if (transaction.getDate().toLocalDate().isAfter(dateFrom) || transaction.getDate().toLocalDate().isEqual(dateFrom)) {
                if (transaction.getDate().toLocalDate().isBefore(dateTo) || transaction.getDate().toLocalDate().isEqual(dateTo)) {
                    report += transaction.getInfo() + "\n";
                }
            }

        }

        return report;
    }

    private List<Transaction> getClientTransactions(Client client) {
        List<Transaction> transactions = new ArrayList<>();

        for (Account account : client.getAccounts()) {
            transactions.addAll(account.getTransactions());
        }

        return transactions;
    }

    private String reportByDate() {

        if (clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No clients");
            return null;
        }

        LocalDate dateFrom = HelperFunctions.askDateLessOrEqualNow("Enter date From");
        if (dateFrom == null) return null;

        LocalDate dateTo = HelperFunctions.askDateGreaterOrEqualOtherDate(dateFrom, "Enter date To");
        if (dateTo == null) return null;

        return reportByDate(dateFrom, dateTo);
    }

    private String reportByClient() {
        if (clients.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No clients");
            return null;
        }
        Client client = (Client) HelperFunctions.chooseObjectFromList(clients);
        if (client == null) return null;

        String report = client + "\n";
        for (Account account : client.getAccounts()) {
            report += account + "\n";
            for (Transaction tr : account.getTransactions()) {
                report = report + tr + "\n";
            }

        }
        return report;
    }

    public String generalReport() {
        String report = "";
        for (Client client : clients) {
            report += client + " \n";
            for (Account account : client.getAccounts()) {
                report += account + "\n";
                for (Transaction transaction : account.getTransactions()) {
                    report += transaction + "\n";
                }

            }

        }
        return report;
    }

    public String reportByDate(LocalDate dateFrom, LocalDate dateTo) {

        String report = "";

        List<Transaction> transactions = getTransactions();

        sortTransactions(transactions);

        for (Transaction transaction : transactions) {
            if (transaction.getDate().toLocalDate().isAfter(dateFrom) || transaction.getDate().toLocalDate().isEqual(dateFrom)) {
                if (transaction.getDate().toLocalDate().isBefore(dateTo) || transaction.getDate().toLocalDate().isEqual(dateTo)) {
                    report += transaction.getInfo() + "\n";
                }
            }

        }

        return report;
    }

    private List<Transaction> getTransactions() {

        List<Transaction> transactions = new ArrayList<>();

        for (Client client : clients) {
            for (Account account : client.getAccounts()) {
                transactions.addAll(account.getTransactions());
            }
        }
        return transactions;

    }

    private Transaction getOldestTransaction(List<Transaction> transactions) {

        LocalDateTime oldestDate = null;

        oldestDate = transactions.get(0).getDate();

        int elementId = 0;

        for (int i = 1; i < transactions.size(); i++) {
            if (transactions.get(i).getDate().isBefore(oldestDate)) {
                oldestDate = transactions.get(i).getDate();
                elementId = i;
            }
        }

        Transaction oldestTransaction = transactions.get(elementId);

        transactions.remove(elementId);

        return oldestTransaction;

    }

    public void sortTransactions(List<Transaction> transactions) {

        List<Transaction> sortedTransactions = new ArrayList<>();

        while (!transactions.isEmpty()) {
            sortedTransactions.add(getOldestTransaction(transactions));
        }

        transactions.addAll(sortedTransactions);

    }


    public boolean searchCBU(int cbu) {
        for (Client client : clients) {
            for (Account account : client.getAccounts()) {
                if (account.getCbu() == cbu) return true;
            }
        }
        return false;
    }

    public Account getAccountByCBU(int cbu) {
        for (Client client : clients) {
            for (Account account : client.getAccounts()) {
                if (account.getCbu() == cbu) return account;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }


    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", clients=" + clients +
                "}\n";
    }


}

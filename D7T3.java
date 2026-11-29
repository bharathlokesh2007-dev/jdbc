import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/company_db";
            String username = "root";
            String password = "bharath66143";
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}

class BankAccount {
    private int accountId;
    private String customerName;
    private double balance;

    BankAccount(int accountId, String customerName, double balance) {
        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double calculateInterest() {
        return 0;
    }

    public void display() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest());
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.04;
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.02;
    }
}

class BankAccountDAO {
    private Connection con;

    BankAccountDAO() {
        con = DBConnection.getConnection();
    }

    boolean isConnected() {
        return con != null;
    }

    void addAccount(BankAccount account, String accountType) {
        if (con == null) return;

        try {
            String sql = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, account.getBalance());

            ps.executeUpdate();
            System.out.println("Account created successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    BankAccount searchAccount(int id) {
        if (con == null) return null;

        try {
            String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String type = rs.getString("accountType");
                int accountId = rs.getInt("accountId");
                String name = rs.getString("customerName");
                double balance = rs.getDouble("balance");

                if (type.equalsIgnoreCase("Savings")) {
                    return new SavingsAccount(accountId, name, balance);
                } else {
                    return new CurrentAccount(accountId, name, balance);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    void deposit(int id, double amount) {
        if (con == null) return;

        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
            return;
        }

        BankAccount account = searchAccount(id);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double newBalance = account.getBalance() + amount;
        updateBalance(id, newBalance);
    }

    void withdraw(int id, double amount) {
        if (con == null) return;

        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
            return;
        }

        BankAccount account = searchAccount(id);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        if (amount > account.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        double newBalance = account.getBalance() - amount;
        updateBalance(id, newBalance);
    }

    void updateBalance(int id, double balance) {
        if (con == null) return;

        try {
            String sql = "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, balance);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance updated successfully.");
                BankAccount account = searchAccount(id);

                if (account != null) {
                    account.display();
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void closeConnection() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

public class D7T3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        if (!dao.isConnected()) {
            System.out.println("Check your database connection.");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                case 2:
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Balance cannot be negative.");
                        break;
                    }

                    BankAccount account;

                    if (choice == 1) {
                        account = new SavingsAccount(id, name, balance);
                        dao.addAccount(account, "Savings");
                    } else {
                        account = new CurrentAccount(id, name, balance);
                        dao.addAccount(account, "Current");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int searchId = sc.nextInt();

                    BankAccount found = dao.searchAccount(searchId);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int depositId = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    dao.deposit(depositId, depositAmount);
                    break;

                case 5:
                    System.out.print("Enter Account ID: ");
                    int withdrawId = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    dao.withdraw(withdrawId, withdrawAmount);
                    break;

                case 0:
                    dao.closeConnection();
                    System.out.println("Thank you for using the Banking System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
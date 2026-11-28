import java.sql.*;
import java.util.Scanner;
public class D6T7 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_management";
        String name = "root";
        String password = "bharath66143";
        try {
            Connection con = DriverManager.getConnection(url, name, password);
            String query = "CREATE TABLE bank_accounts(account_id INT PRIMARY KEY, customer_name VARCHAR(100), account_type VARCHAR(30), balance DOUBLE)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            String query1 = "INSERT INTO bank_accounts(account_id,customer_name,account_type,balance) VALUES(?,?,?,?)";
            PreparedStatement ps1 = con.prepareStatement(query1);

            ps1.setInt(1, 201);
            ps1.setString(2, "Bharath");
            ps1.setString(3, "Savings");
            ps1.setDouble(4, 10000);
            ps1.executeUpdate();

            System.out.println("Bank account created");

            String query2 = "SELECT * FROM bank_accounts";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ResultSet rs = ps2.executeQuery();

            while(rs.next()) {
                System.out.println(
                    rs.getInt("account_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("account_type") + " " +
                    rs.getDouble("balance")
                );
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter account ID: ");
            int id = sc.nextInt();

            String query3 = "SELECT * FROM bank_accounts WHERE account_id = ?";
            PreparedStatement ps3 = con.prepareStatement(query3);
            ps3.setInt(1, id);
            ResultSet rs3 = ps3.executeQuery();

            if(rs3.next()) {
                System.out.println(
                    rs3.getInt("account_id") + " " +
                    rs3.getString("customer_name") + " " +
                    rs3.getString("account_type") + " " +
                    rs3.getDouble("balance")
                );

                System.out.print("Enter deposit amount: ");
                double deposit = sc.nextDouble();

                if(deposit > 0) {
                    String query4 = "UPDATE bank_accounts SET balance = balance + ? WHERE account_id = ?";
                    PreparedStatement ps4 = con.prepareStatement(query4);
                    ps4.setDouble(1, deposit);
                    ps4.setInt(2, id);
                    ps4.executeUpdate();

                    System.out.println("Amount deposited successfully");
                } else {
                    System.out.println("Invalid deposit amount");
                }

                String query5 = "SELECT balance FROM bank_accounts WHERE account_id = ?";
                PreparedStatement ps5 = con.prepareStatement(query5);
                ps5.setInt(1, id);
                ResultSet rs5 = ps5.executeQuery();

                double balance = 0;

                if(rs5.next()) {
                    balance = rs5.getDouble("balance");
                }

                System.out.println("Balance: " + balance);

                System.out.print("Enter withdrawal amount: ");
                double withdraw = sc.nextDouble();

                if(withdraw > 0 && withdraw <= balance) {
                    String query6 = "UPDATE bank_accounts SET balance = balance - ? WHERE account_id = ?";
                    PreparedStatement ps6 = con.prepareStatement(query6);
                    ps6.setDouble(1, withdraw);
                    ps6.setInt(2, id);
                    ps6.executeUpdate();

                    System.out.println("Amount withdrawn successfully");
                } else {
                    System.out.println("Insufficient balance or invalid amount");
                }

                String query7 = "SELECT balance FROM bank_accounts WHERE account_id = ?";
                PreparedStatement ps7 = con.prepareStatement(query7);
                ps7.setInt(1, id);
                ResultSet rs7 = ps7.executeQuery();

                if(rs7.next()) {
                    System.out.println("Updated Balance: " + rs7.getDouble("balance"));
                }
            } else {
                System.out.println("Account ID does not exist");
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
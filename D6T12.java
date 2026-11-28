import java.sql.*;
import java.util.Scanner;

public class D6T12 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE electricity_bills (" +
                    "bill_id INT PRIMARY KEY, " +
                    "customer_name VARCHAR(100), " +
                    "units_consumed INT, " +
                    "amount DOUBLE, " +
                    "payment_status VARCHAR(20))";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT INTO electricity_bills VALUES (?,?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(insert);

            ps1.setInt(1, 101);
            ps1.setString(2, "Bharath");
            ps1.setInt(3, 250);
            ps1.setDouble(4, 1800);
            ps1.setString(5, "UNPAID");
            ps1.executeUpdate();

            ps1.setInt(1, 102);
            ps1.setString(2, "Ravi");
            ps1.setInt(3, 150);
            ps1.setDouble(4, 900);
            ps1.setString(5, "PAID");
            ps1.executeUpdate();

            ps1.setInt(1, 103);
            ps1.setString(2, "Kiran");
            ps1.setInt(3, 300);
            ps1.setDouble(4, 2200);
            ps1.setString(5, "UNPAID");
            ps1.executeUpdate();

            System.out.println("Bill Records Inserted Successfully");

            System.out.println("\nAll Electricity Bills:");

            String display = "SELECT * FROM electricity_bills";
            PreparedStatement ps2 = con.prepareStatement(display);
            ResultSet rs = ps2.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("bill_id") + " " +
                        rs.getString("customer_name") + " " +
                        rs.getInt("units_consumed") + " " +
                        rs.getDouble("amount") + " " +
                        rs.getString("payment_status"));
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Bill ID to Search: ");
            int id = sc.nextInt();

            String search =
                    "SELECT * FROM electricity_bills WHERE bill_id = ?";

            PreparedStatement ps3 = con.prepareStatement(search);
            ps3.setInt(1, id);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println(
                        rs3.getInt("bill_id") + " " +
                        rs3.getString("customer_name") + " " +
                        rs3.getInt("units_consumed") + " " +
                        rs3.getDouble("amount") + " " +
                        rs3.getString("payment_status"));
            } else {
                System.out.println("Bill Not Found");
            }

            System.out.println("\nUnpaid Bills:");

            String unpaid =
                    "SELECT * FROM electricity_bills WHERE payment_status='UNPAID'";

            PreparedStatement ps4 = con.prepareStatement(unpaid);
            ResultSet rs4 = ps4.executeQuery();

            while (rs4.next()) {
                System.out.println(
                        rs4.getInt("bill_id") + " " +
                        rs4.getString("customer_name") + " " +
                        rs4.getDouble("amount"));
            }

            System.out.println("\nCustomers Consumed More Than 200 Units:");

            String units =
                    "SELECT * FROM electricity_bills WHERE units_consumed > 200";

            PreparedStatement ps5 = con.prepareStatement(units);
            ResultSet rs5 = ps5.executeQuery();

            while (rs5.next()) {
                System.out.println(
                        rs5.getInt("bill_id") + " " +
                        rs5.getString("customer_name") + " " +
                        rs5.getInt("units_consumed"));
            }

            System.out.print("\nEnter Bill ID to Update Payment: ");
            int billId = sc.nextInt();

            String update =
                    "UPDATE electricity_bills SET payment_status='PAID' WHERE bill_id=?";

            PreparedStatement ps6 = con.prepareStatement(update);
            ps6.setInt(1, billId);

            int rows = ps6.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment Status Updated Successfully");
            } else {
                System.out.println("Bill ID Not Found");
            }

            String total =
                    "SELECT SUM(amount) AS total_unpaid FROM electricity_bills WHERE payment_status='UNPAID'";

            PreparedStatement ps7 = con.prepareStatement(total);
            ResultSet rs7 = ps7.executeQuery();

            if (rs7.next()) {
                System.out.println(
                        "\nTotal Unpaid Bill Amount: " +
                        rs7.getDouble("total_unpaid"));
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
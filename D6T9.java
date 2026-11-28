import java.sql.*;
import java.util.Scanner;

public class D6T9 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE IF NOT EXISTS orders(" +
                    "order_id INT PRIMARY KEY, " +
                    "customer_name VARCHAR(100), " +
                    "product_name VARCHAR(100), " +
                    "quantity INT, " +
                    "total_amount DOUBLE, " +
                    "order_status VARCHAR(30))";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT INTO orders(order_id, customer_name, product_name, quantity, total_amount, order_status) " +
                    "VALUES(?,?,?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(insert);

            ps1.setInt(1, 101);
            ps1.setString(2, "Bharath");
            ps1.setString(3, "Laptop");
            ps1.setInt(4, 2);
            ps1.setDouble(5, 90000);
            ps1.setString(6, "Pending");

            ps1.executeUpdate();

            System.out.println("Order inserted successfully");

            String display = "SELECT * FROM orders";

            PreparedStatement ps2 = con.prepareStatement(display);
            ResultSet rs = ps2.executeQuery();

            System.out.println("\nAll Orders:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("order_id") + " " +
                        rs.getString("customer_name") + " " +
                        rs.getString("product_name") + " " +
                        rs.getInt("quantity") + " " +
                        rs.getDouble("total_amount") + " " +
                        rs.getString("order_status")
                );
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Order ID: ");
            int id = sc.nextInt();

            String searchOrder =
                    "SELECT * FROM orders WHERE order_id = ?";

            PreparedStatement ps3 =
                    con.prepareStatement(searchOrder);

            ps3.setInt(1, id);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {

                System.out.println(
                        rs3.getInt("order_id") + " " +
                        rs3.getString("customer_name") + " " +
                        rs3.getString("product_name") + " " +
                        rs3.getInt("quantity") + " " +
                        rs3.getDouble("total_amount") + " " +
                        rs3.getString("order_status")
                );

            } else {

                System.out.println("Order not found");
            }

            sc.nextLine();

            System.out.print("\nEnter Customer Name: ");
            String customer = sc.nextLine();

            String customerOrders =
                    "SELECT * FROM orders WHERE customer_name = ?";

            PreparedStatement ps4 =
                    con.prepareStatement(customerOrders);

            ps4.setString(1, customer);

            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nOrders of Customer:");

            while (rs4.next()) {

                System.out.println(
                        rs4.getInt("order_id") + " " +
                        rs4.getString("product_name") + " " +
                        rs4.getString("order_status")
                );
            }

            System.out.print("\nEnter Order ID to Update Status: ");
            int updateId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Status: ");
            String status = sc.nextLine();

            String update =
                    "UPDATE orders SET order_status = ? WHERE order_id = ?";

            PreparedStatement ps5 =
                    con.prepareStatement(update);

            ps5.setString(1, status);
            ps5.setInt(2, updateId);

            ps5.executeUpdate();

            System.out.println("Order status updated successfully");

            String pending =
                    "SELECT * FROM orders WHERE order_status = 'Pending'";

            PreparedStatement ps6 =
                    con.prepareStatement(pending);

            ResultSet rs6 = ps6.executeQuery();

            System.out.println("\nPending Orders:");

            while (rs6.next()) {

                System.out.println(
                        rs6.getInt("order_id") + " " +
                        rs6.getString("customer_name") + " " +
                        rs6.getString("product_name")
                );
            }

            System.out.print("\nEnter Cancelled Order ID to Delete: ");
            int deleteId = sc.nextInt();

            String delete =
                    "DELETE FROM orders WHERE order_id = ? AND order_status = 'Cancelled'";

            PreparedStatement ps7 =
                    con.prepareStatement(delete);

            ps7.setInt(1, deleteId);

            int rows = ps7.executeUpdate();

            if (rows > 0) {

                System.out.println("Cancelled order deleted successfully");

            } else {

                System.out.println("Order is not cancelled or does not exist");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
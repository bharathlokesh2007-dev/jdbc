import java.sql.*;
import java.util.Scanner;

public class D6T13 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE IF NOT EXISTS products (" +
                    "product_id INT PRIMARY KEY, " +
                    "product_name VARCHAR(100), " +
                    "price DOUBLE)";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT IGNORE INTO products VALUES (?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(insert);

            Object[][] products = {
                    {101, "Laptop", 55000},
                    {102, "Mobile", 25000},
                    {103, "Headphones", 2000},
                    {104, "Keyboard", 1500},
                    {105, "Mouse", 800},
                    {106, "Monitor", 12000},
                    {107, "Printer", 7000},
                    {108, "Tablet", 18000},
                    {109, "Speaker", 3500},
                    {110, "Smart Watch", 5000}
            };

            for (Object[] p : products) {
                ps1.setInt(1, (Integer) p[0]);
                ps1.setString(2, (String) p[1]);
                ps1.setDouble(3, (Double) p[2]);
                ps1.executeUpdate();
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Minimum Price: ");
            double minPrice = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double maxPrice = sc.nextDouble();

            String search =
                    "SELECT product_name, price FROM products WHERE price BETWEEN ? AND ?";

            PreparedStatement ps2 = con.prepareStatement(search);

            ps2.setDouble(1, minPrice);
            ps2.setDouble(2, maxPrice);

            ResultSet rs = ps2.executeQuery();

            boolean found = false;

            System.out.println("\nProducts Within Price Range:");

            while (rs.next()) {

                found = true;

                System.out.println(
                        rs.getString("product_name") + " - Rs." +
                        rs.getDouble("price")
                );
            }
            if (!found) {
                System.out.println("No products available in this price range.");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
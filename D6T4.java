import java.sql.*;

public class D6T4 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String name = "root";
        String password = "bharath66143";

        try {
            Connection con = DriverManager.getConnection(url, name, password);

            String query = "INSERT INTO customers VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "Bharath");
            ps.setString(3, "b@gmail.com");
            ps.setString(4, "1234567890");
            ps.setString(5, "Chittoor");

            ps.executeUpdate();

            System.out.println("Customer inserted successfully");

            String query1 = "SELECT * FROM customers";

            PreparedStatement ps2 = con.prepareStatement(query1);

            ResultSet rs = ps2.executeQuery();

            while (rs.next()) {

                System.out.println(
                    rs.getInt("customer_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("email") + " " +
                    rs.getString("phone") + " " +
                    rs.getString("city")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
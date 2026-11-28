import java.sql.*;
import java.util.Scanner;

public class D6T11 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE IF NOT EXISTS Student3(" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(100), " +
                    "age INT, " +
                    "subject VARCHAR(100))";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT IGNORE INTO Student3(id, name, age, subject) " +
                    "VALUES(?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(insert);

            ps1.setInt(1, 101);
            ps1.setString(2, "Bharath");
            ps1.setInt(3, 23);
            ps1.setString(4, "Java");

            ps1.executeUpdate();

            System.out.println("Student registered successfully");

            String display = "SELECT * FROM Student3";

            PreparedStatement ps2 = con.prepareStatement(display);
            ResultSet rs = ps2.executeQuery();

            System.out.println("\nAll Registered Students:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("subject")
                );
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Student ID: ");
            int id = sc.nextInt();

            String searchId =
                    "SELECT * FROM Student3 WHERE id = ?";

            PreparedStatement ps3 =
                    con.prepareStatement(searchId);

            ps3.setInt(1, id);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {

                System.out.println(
                        rs3.getInt("id") + " " +
                        rs3.getString("name") + " " +
                        rs3.getInt("age") + " " +
                        rs3.getString("subject")
                );

            } else {

                System.out.println("Student not found");
            }

            System.out.print("\nEnter Student ID to Delete: ");
            int deleteId = sc.nextInt();

            String delete =
                    "DELETE FROM Student3 WHERE id = ?";

            PreparedStatement ps6 =
                    con.prepareStatement(delete);

            ps6.setInt(1, deleteId);

            int rows = ps6.executeUpdate();

            if (rows > 0) {

                System.out.println("Student deleted successfully");

            } else {

                System.out.println("No record was deleted");
            }

            String remain = "SELECT * FROM Student3";

            PreparedStatement ps4 = con.prepareStatement(remain);

            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nRemaining Students:");

            while (rs4.next()) {

                System.out.println(
                        rs4.getInt("id") + " " +
                        rs4.getString("name") + " " +
                        rs4.getInt("age") + " " +
                        rs4.getString("subject")
                );
            }

            con.close();
            sc.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
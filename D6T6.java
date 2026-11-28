
import java.sql.*;
import java.util.Scanner;

public class D6T6 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_management";
        String name = "root";
        String password = "bharath66143";

        try {
            Connection con = DriverManager.getConnection(url, name, password);

            String query = "CREATE TABLE IF NOT EXISTS employees(employee_id INT PRIMARY KEY, employee_name VARCHAR(100), designation VARCHAR(50), salary DOUBLE, department VARCHAR(50))";
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();

            String query1 = "INSERT IGNORE INTO employees VALUES(?,?,?,?,?)";
            PreparedStatement ps1 = con.prepareStatement(query1);

            ps1.setInt(1, 101);
            ps1.setString(2, "Bharath");
            ps1.setString(3, "Developer");
            ps1.setDouble(4, 25000);
            ps1.setString(5, "IT");
            ps1.executeUpdate();

            ps1.setInt(1, 102);
            ps1.setString(2, "Rahul");
            ps1.setString(3, "Tester");
            ps1.setDouble(4, 30000);
            ps1.setString(5, "Testing");
            ps1.executeUpdate();

            ps1.setInt(1, 103);
            ps1.setString(2, "Priya");
            ps1.setString(3, "Manager");
            ps1.setDouble(4, 45000);
            ps1.setString(5, "HR");
            ps1.executeUpdate();

            ps1.setInt(1, 104);
            ps1.setString(2, "Suresh");
            ps1.setString(3, "Analyst");
            ps1.setDouble(4, 35000);
            ps1.setString(5, "Finance");
            ps1.executeUpdate();

            ps1.setInt(1, 105);
            ps1.setString(2, "Kiran");
            ps1.setString(3, "Designer");
            ps1.setDouble(4, 28000);
            ps1.setString(5, "Design");
            ps1.executeUpdate();

            System.out.println("Employee records inserted");

            String query2 = "SELECT * FROM employees";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ResultSet rs = ps2.executeQuery();

            while(rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("designation") + " " +
                    rs.getDouble("salary") + " " +
                    rs.getString("department")
                );
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter new salary: ");
            double salary = sc.nextDouble();

            String query3 = "UPDATE employees SET salary = ? WHERE employee_id = ?";
            PreparedStatement ps3 = con.prepareStatement(query3);
            ps3.setDouble(1, salary);
            ps3.setInt(2, id);

            int rows = ps3.executeUpdate();

            if(rows > 0) {
                System.out.println("Salary updated successfully");

                String query4 = "SELECT * FROM employees WHERE employee_id = ?";
                PreparedStatement ps4 = con.prepareStatement(query4);
                ps4.setInt(1, id);
                ResultSet rs4 = ps4.executeQuery();

                if(rs4.next()) {
                    System.out.println(
                        rs4.getInt("employee_id") + " " +
                        rs4.getString("employee_name") + " " +
                        rs4.getString("designation") + " " +
                        rs4.getDouble("salary") + " " +
                        rs4.getString("department")
                    );
                }
            } else {
                System.out.println("Employee ID does not exist");
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
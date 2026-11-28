import java.sql.*;
import java.util.Scanner;

public class D6T14 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE employees5 (" +
                    "employee_id INT PRIMARY KEY, " +
                    "employee_name VARCHAR(100), " +
                    "department VARCHAR(50), " +
                    "salary DOUBLE)";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT IGNORE INTO employees5 VALUES " +
                    "(101,'Ravi','IT',50000)," +
                    "(102,'Suresh','HR',30000)," +
                    "(103,'Kiran','IT',60000)," +
                    "(104,'Arun','Finance',45000)," +
                    "(105,'Priya','HR',35000)," +
                    "(106,'Manoj','IT',40000)," +
                    "(107,'Divya','Finance',55000)," +
                    "(108,'Anil','Sales',25000)," +
                    "(109,'Sneha','Sales',35000)," +
                    "(110,'Vijay','Finance',50000)";

            PreparedStatement ps1 = con.prepareStatement(insert);
            ps1.executeUpdate();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Department: ");
            String department = sc.next();

            String search =
                    "SELECT * FROM employees5 WHERE department = ?";

            PreparedStatement ps2 = con.prepareStatement(search);
            ps2.setString(1, department);

            ResultSet rs = ps2.executeQuery();

            System.out.println("\nemployees5 in " + department + " Department:");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("employee_id") + " " +
                        rs.getString("employee_name") + " " +
                        rs.getString("department") + " " +
                        rs.getDouble("salary")
                );
            }

            String count =
                    "SELECT department, COUNT(*) AS total " +
                    "FROM employees5 GROUP BY department";

            PreparedStatement ps3 = con.prepareStatement(count);
            ResultSet rs1 = ps3.executeQuery();

            System.out.println("\nDepartment-wise Employee Count:");

            while (rs1.next()) {
                System.out.println(
                        rs1.getString("department") + " - " +
                        rs1.getInt("total")
                );
            }

            String average =
                    "SELECT AVG(salary) AS avg_salary FROM employees5";

            PreparedStatement ps4 = con.prepareStatement(average);
            ResultSet rs2 = ps4.executeQuery();

            if (rs2.next()) {
                System.out.println(
                        "\nAverage Salary: " +
                        rs2.getDouble("avg_salary")
                );
            }

            String aboveAverage =
                    "SELECT e.employee_name, e.department, e.salary " +
                    "FROM employees5 e " +
                    "WHERE e.salary > " +
                    "(SELECT AVG(salary) FROM employees5 " +
                    "WHERE department = e.department)";

            PreparedStatement ps5 = con.prepareStatement(aboveAverage);
            ResultSet rs3 = ps5.executeQuery();

            System.out.println("\nemployees5 Above Department Average:");

            while (rs3.next()) {
                System.out.println(
                        rs3.getString("employee_name") + " " +
                        rs3.getString("department") + " " +
                        rs3.getDouble("salary")
                );
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
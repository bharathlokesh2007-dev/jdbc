import java.sql.*;

class employees {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String username = "root";
        String password = "bharath66143";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            String query = "INSERT INTO employees1 VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "bharath");
            ps.setString(3, "manager");
            ps.setDouble(4, 200000.0);
            ps.setString(5, "IT");

            ps.executeUpdate();

            System.out.println("Employee inserted successfully");

            String query2 = "SELECT * FROM employees1";

            PreparedStatement ps1 = con.prepareStatement(query2);

            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String designation = rs.getString("designation");
                double salary = rs.getDouble("salary");
                String department = rs.getString("department");

                System.out.println(id + " " + name + " " +
                    designation + " " + salary + " " + department);
            }

            int searchId = 101;

            String query3 = "SELECT employee_name, designation, salary " +
                            "FROM employees1 WHERE employee_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setInt(1, searchId);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {

                System.out.println("Employee Name: " +
                    rs2.getString("employee_name"));

                System.out.println("Designation: " +
                    rs2.getString("designation"));

                System.out.println("Salary: " +
                    rs2.getDouble("salary"));

            } else {

                System.out.println("Employee ID does not exist");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
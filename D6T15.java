import java.sql.*;
import java.util.Scanner;

public class D6T15 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE attendance (" +
                    "attendance_id INT PRIMARY KEY, " +
                    "student_id INT, " +
                    "student_name VARCHAR(100), " +
                    "total_classes INT, " +
                    "attended_classes INT, " +
                    "attendance_percentage DOUBLE)";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT IGNORE INTO attendance VALUES " +
                    "(1,101,'Ravi',100,90,90)," +
                    "(2,102,'Suresh',100,70,70)," +
                    "(3,103,'Kiran',100,95,95)," +
                    "(4,104,'Arun',100,60,60)," +
                    "(5,105,'Priya',100,85,85)," +
                    "(6,106,'Manoj',100,72,72)," +
                    "(7,107,'Divya',100,98,98)," +
                    "(8,108,'Anil',100,50,50)," +
                    "(9,109,'Sneha',100,92,92)," +
                    "(10,110,'Vijay',100,80,80)";

            PreparedStatement ps1 = con.prepareStatement(insert);
            ps1.executeUpdate();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            String search =
                    "SELECT * FROM attendance WHERE student_id = ?";

            PreparedStatement ps2 = con.prepareStatement(search);
            ps2.setInt(1, studentId);

            ResultSet rs = ps2.executeQuery();

            if (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Student Name: " + rs.getString("student_name"));
                System.out.println("Total Classes: " + rs.getInt("total_classes"));
                System.out.println("Attended Classes: " + rs.getInt("attended_classes"));
                System.out.println("Attendance: " + rs.getDouble("attendance_percentage") + "%");

            } else {
                System.out.println("Student not found");
            }

            String display =
                    "SELECT * FROM attendance";

            PreparedStatement ps3 = con.prepareStatement(display);
            ResultSet rs1 = ps3.executeQuery();

            System.out.println("\nAll Attendance Records:");

            while (rs1.next()) {
                System.out.println(
                        rs1.getInt("student_id") + " " +
                        rs1.getString("student_name") + " " +
                        rs1.getInt("total_classes") + " " +
                        rs1.getInt("attended_classes") + " " +
                        rs1.getDouble("attendance_percentage")
                );
            }

            String below =
                    "SELECT student_name, attendance_percentage " +
                    "FROM attendance WHERE attendance_percentage < 75";

            PreparedStatement ps4 = con.prepareStatement(below);
            ResultSet rs2 = ps4.executeQuery();

            System.out.println("\nStudents Below 75% Attendance:");

            while (rs2.next()) {
                System.out.println(
                        rs2.getString("student_name") + " - " +
                        rs2.getDouble("attendance_percentage") + "%"
                );
            }

            String above =
                    "SELECT student_name, attendance_percentage " +
                    "FROM attendance WHERE attendance_percentage > 90";

            PreparedStatement ps5 = con.prepareStatement(above);
            ResultSet rs3 = ps5.executeQuery();

            System.out.println("\nStudents Above 90% Attendance:");

            while (rs3.next()) {
                System.out.println(
                        rs3.getString("student_name") + " - " +
                        rs3.getDouble("attendance_percentage") + "%"
                );
            }

            System.out.print("\nEnter Student ID to Update: ");
            int id = sc.nextInt();

            String update =
                    "UPDATE attendance SET " +
                    "total_classes = total_classes + 1, " +
                    "attended_classes = attended_classes + 1, " +
                    "attendance_percentage = " +
                    "(attended_classes + 1) * 100.0 / (total_classes + 1) " +
                    "WHERE student_id = ?";

            PreparedStatement ps6 = con.prepareStatement(update);
            ps6.setInt(1, id);

            ps6.executeUpdate();

            System.out.println("Attendance Updated Successfully");

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

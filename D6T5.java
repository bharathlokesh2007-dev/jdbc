import java.sql.*;

public class D6T5 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_management";
        String name = "root";
        String password = "bharath66143";

        try {
            Connection con = DriverManager.getConnection(url, name, password);

            String query = "INSERT INTO student_marks VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 6);
            ps.setInt(2, 104);
            ps.setString(3, "Java");
            ps.setInt(4, 78);
            ps.setString(5, "Pass");
            ps.executeUpdate();

            System.out.println("Record inserted successfully");

            String query1 = "SELECT * FROM student_marks";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs = ps1.executeQuery();

            while(rs.next()) {
                System.out.println(
                    rs.getInt("mark_id") + " " +
                    rs.getInt("student_id") + " " +
                    rs.getString("subject") + " " +
                    rs.getInt("marks") + " " +
                    rs.getString("result")
                );
            }

            String query2 = "SELECT * FROM student_marks WHERE student_id = ?";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ps2.setInt(1, 104);
            ResultSet rs2 = ps2.executeQuery();

            while(rs2.next()) {
                System.out.println(
                    rs2.getString("subject") + " " +
                    rs2.getInt("marks") + " " +
                    rs2.getString("result")
                );
            }

            String query3 = "SELECT * FROM student_marks WHERE marks > 80";
            PreparedStatement ps3 = con.prepareStatement(query3);
            ResultSet rs3 = ps3.executeQuery();

            while(rs3.next()) {
                System.out.println(
                    rs3.getInt("student_id") + " " +
                    rs3.getString("subject") + " " +
                    rs3.getInt("marks")
                );
            }

            String query4 = "SELECT * FROM student_marks WHERE marks < 35";
            PreparedStatement ps4 = con.prepareStatement(query4);
            ResultSet rs4 = ps4.executeQuery();

            while(rs4.next()) {
                System.out.println(
                    rs4.getInt("student_id") + " " +
                    rs4.getString("subject") + " " +
                    rs4.getInt("marks") + " " +
                    rs4.getString("result")
                );
            }

            String query5 = "UPDATE student_marks SET marks = ?, result = ? WHERE mark_id = ?";
            PreparedStatement ps5 = con.prepareStatement(query5);

            ps5.setInt(1, 85);
            ps5.setString(2, "Pass");
            ps5.setInt(3, 6);
            ps5.executeUpdate();

            System.out.println("Marks updated successfully");

            String query6 = "SELECT MAX(marks) FROM student_marks";
            PreparedStatement ps6 = con.prepareStatement(query6);
            ResultSet rs6 = ps6.executeQuery();

            if(rs6.next()) {
                System.out.println("Highest Marks: " + rs6.getInt(1));
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
import java.sql.*;
import java.util.Scanner;

class StudentResult {
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    StudentResult(int resultId, int studentId, String studentName,
                 String subject, int marks) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = marks >= 35 ? "Pass" : "Fail";
    }

    int getResultId() {
        return resultId;
    }

    int getStudentId() {
        return studentId;
    }

    String getStudentName() {
        return studentName;
    }

    String getSubject() {
        return subject;
    }

    int getMarks() {
        return marks;
    }

    String getResult() {
        return result;
    }

    void displayDetails() {
        System.out.println("Result ID: " + resultId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Subject: " + subject);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);
    }
}

interface ResultOperations {
    void insertResult(StudentResult s);

    void retrieveResult(int studentId);

    void updateMarks(int resultId, int marks);

    void deleteResult(int resultId);
}

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3030/exam_db";
            String username = "root";
            String password = "bharath66143";

            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}

class ResultDAO implements ResultOperations {
    Connection con = DBConnection.getConnection();

    @Override
    public void insertResult(StudentResult s) {
        try {
            String sql = "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getResultId());
            ps.setInt(2, s.getStudentId());
            ps.setString(3, s.getStudentName());
            ps.setString(4, s.getSubject());
            ps.setInt(5, s.getMarks());
            ps.setString(6, s.getResult());

            ps.executeUpdate();

            System.out.println("Result inserted successfully");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void retrieveResult(int studentId) {
        try {
            String sql = "SELECT * FROM exam_results WHERE studentId = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("\n--------------------");

                System.out.println("Result ID: " + rs.getInt("resultId"));
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("Result: " + rs.getString("result"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateMarks(int resultId, int marks) {
        try {
            String result = marks >= 35 ? "Pass" : "Fail";

            String sql = "UPDATE exam_results SET marks = ?, result = ? " +
                         "WHERE resultId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, marks);
            ps.setString(2, result);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Result ID not found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deleteResult(int resultId) {
        try {
            String sql = "DELETE FROM exam_results WHERE resultId = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Result deleted successfully");
            } else {
                System.out.println("Result ID not found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayAbove80() {
        try {
            String sql = "SELECT * FROM exam_results WHERE marks > 80";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println("\n--------------------");
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void calculateAverage() {
        try {
            String sql = "SELECT AVG(marks) AS averageMarks FROM exam_results";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Average Marks: " +
                                   rs.getDouble("averageMarks"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayHighestMarks() {
        try {
            String sql = "SELECT MAX(marks) AS highestMarks FROM exam_results";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Highest Marks: " +
                                   rs.getInt("highestMarks"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

public class D7T9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ResultOperations dao = new ResultDAO();

        while (true) {
            System.out.println("\n===== STUDENT EXAMINATION MANAGEMENT =====");
            System.out.println("1. Insert Result");
            System.out.println("2. Retrieve Result");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Result");
            System.out.println("5. Display Students Scored Above 80");
            System.out.println("6. Calculate Average Marks");
            System.out.println("7. Display Highest Marks");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Result ID: ");
                    int resultId = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    StudentResult s = new StudentResult(
                        resultId, studentId, studentName, subject, marks
                    );

                    dao.insertResult(s);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    dao.retrieveResult(searchId);
                    break;

                case 3:
                    System.out.print("Enter Result ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    dao.updateMarks(updateId, newMarks);
                    break;

                case 4:
                    System.out.print("Enter Result ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteResult(deleteId);
                    break;

                case 5:
                    ((ResultDAO) dao).displayAbove80();
                    break;

                case 6:
                    ((ResultDAO) dao).calculateAverage();
                    break;

                case 7:
                    ((ResultDAO) dao).displayHighestMarks();
                    break;

                case 8:
                    System.out.println("Thank you");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
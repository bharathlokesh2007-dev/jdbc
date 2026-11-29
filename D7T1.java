import java.sql.*;
import java.util.Scanner;
class Student {
    private int studentId;
    private String studentName;
    private int age;
    private String department;
    private String email;
    public Student(int studentId, String studentName, int age, String department, String email) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.email = email;
    }
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public int getAge() {
        return age;
    }
    public String getDepartment() {
        return department;
    }
    public String getEmail() {
        return email;
    }
}
class StudentDAO {
    Connection con;
    public StudentDAO() {
        try {
            String url = "jdbc:mysql://localhost:3306/college_management";
            String username = "root";
            String password = "bharath66143";
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void addStudent(Student s) {
        try {
            String sql = "INSERT INTO students_data (studentId, studentName, age, department, email) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student added successfully");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void viewStudents() {
        try {
            String sql = "SELECT * FROM students_data";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("\nStudent Details");
            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Name: " + rs.getString("studentName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void closeConnection() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
public class D7T1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        Student s = new Student(id, name, age, department, email);
        dao.addStudent(s);
        dao.viewStudents();
        dao.closeConnection();
        sc.close();
    }
}
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;
    private double marks;

    Student(int studentId, String studentName, String department,
            int age, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    int getStudentId() {
        return studentId;
    }

    String getStudentName() {
        return studentName;
    }

    String getDepartment() {
        return department;
    }

    int getAge() {
        return age;
    }

    double getMarks() {
        return marks;
    }

    void setMarks(double marks) {
        this.marks = marks;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }
}

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3030/college_management1";
            String username = "root";
            String password = "bharath66143";

            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}

class StudentDAO {
    Connection con = DBConnection.getConnection();

    ArrayList<Student> studentList = new ArrayList<>();

    void loadStudents() {
        try {
            String sql = "SELECT * FROM students";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            studentList.clear();

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                studentList.add(s);
            }

            System.out.println("Students loaded into ArrayList");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void addStudent(Student s) {
        try {
            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                studentList.add(s);
                System.out.println("Student added successfully");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayStudents() {
        for (Student s : studentList) {
            System.out.println("\n--------------------");
            s.display();
        }
    }

    void searchStudent(int id) {
        for (Student s : studentList) {
            if (s.getStudentId() == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found");
    }

    void displayByDepartment(String department) {
        for (Student s : studentList) {
            if (s.getDepartment().equalsIgnoreCase(department)) {
                System.out.println("\n--------------------");
                s.display();
            }
        }
    }

    void updateMarks(int id, double marks) {
        try {
            String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (Student s : studentList) {
                    if (s.getStudentId() == id) {
                        s.setMarks(marks);
                        break;
                    }
                }

                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Student not found in database");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void deleteStudent(int id) {
        try {
            String sql = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (Student s : studentList) {
                    if (s.getStudentId() == id) {
                        studentList.remove(s);
                        break;
                    }
                }

                System.out.println("Student deleted successfully");
            } else {
                System.out.println("Student not found in database");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void totalStudents() {
        System.out.println("Total Students: " + studentList.size());
    }
}

public class D7T11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        dao.loadStudents();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Display All Students");
            System.out.println("2. Search Student");
            System.out.println("3. Display By Department");
            System.out.println("4. Update Marks");
            System.out.println("5. Add Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Total Students");
            System.out.println("8. Reload Students From Database");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.displayStudents();
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    dao.searchStudent(searchId);
                    break;

                case 3:
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    dao.displayByDepartment(department);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    double marks = sc.nextDouble();

                    dao.updateMarks(updateId, marks);
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double studentMarks = sc.nextDouble();

                    Student s = new Student(
                        id, name, dept, age, studentMarks
                    );

                    dao.addStudent(s);
                    break;

                case 6:
                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId);
                    break;

                case 7:
                    dao.totalStudents();
                    break;

                case 8:
                    dao.loadStudents();
                    break;

                case 9:
                    System.out.println("Thank you");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
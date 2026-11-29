import java.sql.*;
import java.util.*;

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/academic_db";
            String username = "root";
            String password = "bharath6613";

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully");
            return con;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}

class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;

    Student(int studentId, String studentName, String department, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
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

    void display() {
        System.out.println(studentId + " | " + studentName + " | "
                + department + " | " + age);
    }
}

class StudentMarks {
    private int markId;
    private int studentId;
    private String subject;
    private int marks;

    StudentMarks(int markId, int studentId, String subject, int marks) {
        this.markId = markId;
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    int getMarkId() {
        return markId;
    }

    int getStudentId() {
        return studentId;
    }

    String getSubject() {
        return subject;
    }

    int getMarks() {
        return marks;
    }

    void setMarks(int marks) {
        this.marks = marks;
    }

    void display() {
        System.out.println(markId + " | " + studentId + " | "
                + subject + " | " + marks);
    }
}

class StudentDAO {
    Connection con;

    ArrayList<Student> studentList = new ArrayList<>();
    ArrayList<StudentMarks> marksList = new ArrayList<>();

    HashSet<String> departments = new HashSet<>();

    HashMap<Integer, String> studentMap = new HashMap<>();

    TreeSet<Integer> uniqueMarks = new TreeSet<>();

    StudentDAO() {
        con = DBConnection.getConnection();
    }

    void loadStudents() {
        String sql = "SELECT * FROM students";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            studentList.clear();
            departments.clear();
            studentMap.clear();

            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name = rs.getString("student_name");
                String department = rs.getString("department");
                int age = rs.getInt("age");

                Student s = new Student(id, name, department, age);

                studentList.add(s);
                departments.add(department);
                studentMap.put(id, name);
            }

            System.out.println("Students loaded successfully");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void loadMarks() {
        String sql = "SELECT * FROM marks";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            marksList.clear();
            uniqueMarks.clear();

            while (rs.next()) {
                int markId = rs.getInt("mark_id");
                int studentId = rs.getInt("student_id");
                String subject = rs.getString("subject");
                int marks = rs.getInt("marks");

                StudentMarks sm = new StudentMarks(
                        markId, studentId, subject, marks);

                marksList.add(sm);
                uniqueMarks.add(marks);
            }

            System.out.println("Marks loaded successfully");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayStudents() {
        System.out.println("\nAll Students:");

        if (studentList.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        for (Student s : studentList) {
            s.display();
        }
    }

    void searchStudent(int id) {
        if (studentMap.containsKey(id)) {
            System.out.println("Student Name: " + studentMap.get(id));
        } else {
            System.out.println("Student not found");
        }
    }

    void displayDepartments() {
        System.out.println("\nUnique Departments:");

        for (String department : departments) {
            System.out.println(department);
        }
    }

    void displayUniqueMarks() {
        System.out.println("\nUnique Marks in Ascending Order:");

        for (int marks : uniqueMarks) {
            System.out.println(marks);
        }
    }

    void calculateAverageMarks() {
        if (marksList.isEmpty()) {
            System.out.println("No marks available");
            return;
        }

        int total = 0;

        for (StudentMarks sm : marksList) {
            total += sm.getMarks();
        }

        double average = (double) total / marksList.size();

        System.out.println("Average Marks: " + average);
    }

    void displayAbove80() {
        System.out.println("\nStudents Scoring Above 80:");

        for (StudentMarks sm : marksList) {
            if (sm.getMarks() > 80) {
                String name = studentMap.get(sm.getStudentId());

                if (name != null) {
                    System.out.println(name + " | "
                            + sm.getSubject() + " | "
                            + sm.getMarks());
                }
            }
        }
    }

    void addStudent(int id, String name, String department, int age) {
        String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);
            ps.setInt(4, age);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                Student s = new Student(id, name, department, age);

                studentList.add(s);
                departments.add(department);
                studentMap.put(id, name);

                System.out.println("Student added successfully");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void addMarks(int markId, int studentId, String subject, int marks) {
        String sql = "INSERT INTO marks VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, markId);
            ps.setInt(2, studentId);
            ps.setString(3, subject);
            ps.setInt(4, marks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                StudentMarks sm = new StudentMarks(
                        markId, studentId, subject, marks);

                marksList.add(sm);
                uniqueMarks.add(marks);

                System.out.println("Marks added successfully");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void updateMarks(int markId, int newMarks) {
        String sql = "UPDATE marks SET marks = ? WHERE mark_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, newMarks);
            ps.setInt(2, markId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (StudentMarks sm : marksList) {
                    if (sm.getMarkId() == markId) {
                        sm.setMarks(newMarks);
                    }
                }

                uniqueMarks.clear();

                for (StudentMarks sm : marksList) {
                    uniqueMarks.add(sm.getMarks());
                }

                System.out.println("Marks updated successfully");

            } else {
                System.out.println("Mark record not found");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void deleteStudent(int id) {
        try {
            con.setAutoCommit(false);

            String deleteMarks = "DELETE FROM marks WHERE student_id = ?";

            try (PreparedStatement ps1 = con.prepareStatement(deleteMarks)) {
                ps1.setInt(1, id);
                ps1.executeUpdate();
            }

            String deleteStudent = "DELETE FROM students WHERE student_id = ?";

            int rows;

            try (PreparedStatement ps2 = con.prepareStatement(deleteStudent)) {
                ps2.setInt(1, id);
                rows = ps2.executeUpdate();
            }

            if (rows > 0) {
                con.commit();

                studentList.removeIf(s -> s.getStudentId() == id);
                studentMap.remove(id);
                marksList.removeIf(sm -> sm.getStudentId() == id);

                departments.clear();

                for (Student s : studentList) {
                    departments.add(s.getDepartment());
                }

                uniqueMarks.clear();

                for (StudentMarks sm : marksList) {
                    uniqueMarks.add(sm.getMarks());
                }

                System.out.println("Student and marks deleted successfully");

            } else {
                con.rollback();
                System.out.println("Student not found");
            }

            con.setAutoCommit(true);

        } catch (SQLException e) {
            try {
                con.rollback();
                con.setAutoCommit(true);
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println(e.getMessage());
        }
    }

    void academicReport() {
        System.out.println("\n===== COMPLETE ACADEMIC REPORT =====");

        for (Student s : studentList) {
            System.out.println("\nStudent ID: " + s.getStudentId());
            System.out.println("Name: " + s.getStudentName());
            System.out.println("Department: " + s.getDepartment());
            System.out.println("Age: " + s.getAge());

            int total = 0;
            int count = 0;

            System.out.println("Subject | Marks");

            for (StudentMarks sm : marksList) {
                if (sm.getStudentId() == s.getStudentId()) {
                    System.out.println(sm.getSubject() + " | " + sm.getMarks());

                    total += sm.getMarks();
                    count++;
                }
            }

            if (count > 0) {
                double average = (double) total / count;

                System.out.println("Total Marks: " + total);
                System.out.println("Average Marks: " + average);

                if (average >= 80) {
                    System.out.println("Performance: Excellent");
                } else if (average >= 60) {
                    System.out.println("Performance: Good");
                } else if (average >= 40) {
                    System.out.println("Performance: Pass");
                } else {
                    System.out.println("Performance: Fail");
                }

            } else {
                System.out.println("No marks available");
            }
        }
    }
}

public class D7T20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        if (dao.con == null) {
            System.out.println("Database connection failed");
            sc.close();
            return;
        }

        dao.loadStudents();
        dao.loadMarks();

        while (true) {
            System.out.println("\n===== STUDENT ACADEMIC MANAGEMENT =====");
            System.out.println("1. Display All Students");
            System.out.println("2. Search Student");
            System.out.println("3. Display Departments");
            System.out.println("4. Display Unique Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Students Above 80");
            System.out.println("7. Add Student");
            System.out.println("8. Add Student Marks");
            System.out.println("9. Update Student Marks");
            System.out.println("10. Delete Student");
            System.out.println("11. Complete Academic Report");
            System.out.println("12. Reload Data");
            System.out.println("13. Exit");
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
                    dao.displayDepartments();
                    break;

                case 4:
                    dao.displayUniqueMarks();
                    break;

                case 5:
                    dao.calculateAverageMarks();
                    break;

                case 6:
                    dao.displayAbove80();
                    break;

                case 7:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    dao.addStudent(id, name, department, age);
                    break;

                case 8:
                    System.out.print("Enter Mark ID: ");
                    int markId = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    dao.addMarks(markId, studentId, subject, marks);
                    break;

                case 9:
                    System.out.print("Enter Mark ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    dao.updateMarks(updateId, newMarks);
                    break;

                case 10:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId);
                    break;

                case 11:
                    dao.academicReport();
                    break;

                case 12:
                    dao.loadStudents();
                    dao.loadMarks();
                    break;

                case 13:
                    System.out.println("Thank you");
                    sc.close();

                    try {
                        dao.con.close();
                    } catch (SQLException e) {
                        System.out.println(e.getMessage());
                    }

                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
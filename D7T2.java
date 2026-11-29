import java.sql.*;
import java.util.Scanner;
class Employee {
    private int employeeId;
    private String employeeName;
    private String designation;
    private double salary;
    private String department;
    public Employee(int employeeId, String employeeName, String designation, double salary, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public String getDesignation() {
        return designation;
    }
    public double getSalary() {
        return salary;
    }
    public String getDepartment() {
        return department;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
}
class EmployeeDAO {
    Connection con;
    public EmployeeDAO() {
        try {
            String url = "jdbc:mysql://localhost:3306/company_db";
            String username = "root";
            String password = "bharath66143";
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void addEmployee(Employee e) {
        try {
            String sql = "INSERT INTO employees (employeeId, employeeName, designation, salary, department) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee added successfully");
            }
        } catch (SQLException e1) {
            System.out.println(e1);
        }
    }
    public void searchEmployee(int id) {
        try {
            String sql = "SELECT * FROM employees WHERE employeeId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Name: " + rs.getString("employeeName"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
            } else {
                System.out.println("Employee not found");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void updateSalary(int id, double newSalary) {
        try {
            String sql = "UPDATE employees SET salary = ? WHERE employeeId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, newSalary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Salary updated successfully");
                searchEmployee(id);
            } else {
                System.out.println("Employee not found");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void updateSalary(int id, int percentage) {
        try {
            String sql = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, percentage);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Salary incremented successfully");
                searchEmployee(id);
            } else {
                System.out.println("Employee not found");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public void viewEmployees() {
        try {
            String sql = "SELECT * FROM employees";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("\nEmployee Details");
            while (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Name: " + rs.getString("employeeName"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("-------------------------");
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
public class D7T2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        System.out.println("1. Add Employee");
        System.out.println("2. Search Employee");
        System.out.println("3. Update Salary");
        System.out.println("4. Increment Salary by Percentage");
        System.out.println("5. View All Employees");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Department: ");
            String department = sc.nextLine();
            Employee e = new Employee(id, name, designation, salary, department);
            dao.addEmployee(e);
        } else if (choice == 2) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            dao.searchEmployee(id);
        } else if (choice == 3) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();
            dao.updateSalary(id, salary);
        } else if (choice == 4) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter Increment Percentage: ");
            int percentage = sc.nextInt();
            dao.updateSalary(id, percentage);
        } else if (choice == 5) {
            dao.viewEmployees();
        } else {
            System.out.println("Invalid choice");
        }
        dao.closeConnection();
        sc.close();
    }
}
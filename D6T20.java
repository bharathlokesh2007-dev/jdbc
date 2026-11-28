import java.sql.*;
import java.util.Scanner;

class D6T20 {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college_management";
        String username = "root";
        String password = "bharath66143";
        return DriverManager.getConnection(url, username, password);
    }
}

class Employee {
    private int employeeId;
    private String employeeName;
    private String email;
    private String department;
    private double salary;

    public Employee(int employeeId, String employeeName, String email, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}

class EmployeeDAO {
    public boolean addEmployee(Employee e) throws SQLException {
        String query = "INSERT INTO employees VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getDepartment());
            ps.setDouble(5, e.getSalary());
            return ps.executeUpdate() > 0;
        }
    }

    public void viewAllEmployees() throws SQLException {
        String query = "SELECT * FROM employees";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                display(rs);
            }
        }
    }

    public void searchEmployee(int id) throws SQLException {
        String query = "SELECT * FROM employees WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    display(rs);
                } else {
                    System.out.println("Employee not found.");
                }
            }
        }
    }

    public boolean updateEmployee(int id, String name, String email, String department) throws SQLException {
        String query = "UPDATE employees SET employee_name=?, email=?, department=? WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSalary(int id, double salary) throws SQLException {
        String query = "UPDATE employees SET salary=? WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {
        String query = "DELETE FROM employees WHERE employee_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public void displayByDepartment(String department) throws SQLException {
        String query = "SELECT * FROM employees WHERE department=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, department);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    display(rs);
                }
            }
        }
    }

    public void highestPaidEmployee() throws SQLException {
        String query = "SELECT * FROM employees WHERE salary=(SELECT MAX(salary) FROM employees)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                display(rs);
            } else {
                System.out.println("No employees found.");
            }
        }
    }

    public void averageSalary() throws SQLException {
        String query = "SELECT AVG(salary) FROM employees";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println("Average Salary: " + rs.getDouble(1));
            }
        }
    }

    private void display(ResultSet rs) throws SQLException {
        System.out.println("ID: " + rs.getInt("employee_id"));
        System.out.println("Name: " + rs.getString("employee_name"));
        System.out.println("Email: " + rs.getString("email"));
        System.out.println("Department: " + rs.getString("department"));
        System.out.println("Salary: " + rs.getDouble("salary"));
        System.out.println("-----------------------------");
    }
}

class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws SQLException {
        if (e.getSalary() < 0) {
            System.out.println("Salary cannot be negative.");
            return;
        }
        if (dao.addEmployee(e)) {
            System.out.println("Employee added successfully.");
        }
    }

    public void viewAllEmployees() throws SQLException {
        dao.viewAllEmployees();
    }

    public void searchEmployee(int id) throws SQLException {
        dao.searchEmployee(id);
    }

    public void updateEmployee(int id, String name, String email, String department) throws SQLException {
        if (dao.updateEmployee(id, name, email, department)) {
            System.out.println("Employee details updated.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateSalary(int id, double salary) throws SQLException {
        if (salary < 0) {
            System.out.println("Salary cannot be negative.");
            return;
        }
        if (dao.updateSalary(id, salary)) {
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void displayByDepartment(String department) throws SQLException {
        dao.displayByDepartment(department);
    }

    public void highestPaidEmployee() throws SQLException {
        dao.highestPaidEmployee();
    }

    public void averageSalary() throws SQLException {
        dao.averageSalary();
    }
}

public class D6T19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");
            System.out.print("Enter Your Choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Employee ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Department: ");
                        String department = sc.nextLine();
                        System.out.print("Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());
                        Employee e = new Employee(id, name, email, department, salary);
                        service.addEmployee(e);
                        break;

                    case 2:
                        service.viewAllEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        service.searchEmployee(Integer.parseInt(sc.nextLine()));
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        int updateId = Integer.parseInt(sc.nextLine());
                        System.out.print("New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("New Email: ");
                        String newEmail = sc.nextLine();
                        System.out.print("New Department: ");
                        String newDepartment = sc.nextLine();
                        service.updateEmployee(updateId, newName, newEmail, newDepartment);
                        break;

                    case 5:
                        System.out.print("Enter Employee ID: ");
                        int salaryId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter New Salary: ");
                        double newSalary = Double.parseDouble(sc.nextLine());
                        service.updateSalary(salaryId, newSalary);
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        service.deleteEmployee(Integer.parseInt(sc.nextLine()));
                        break;

                    case 7:
                        System.out.print("Enter Department: ");
                        service.displayByDepartment(sc.nextLine());
                        break;

                    case 8:
                        service.highestPaidEmployee();
                        break;

                    case 9:
                        service.averageSalary();
                        break;

                    case 10:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            } catch (SQLException ex) {
                System.out.println("Database Error: " + ex.getMessage());
            }
        }
    }
}
import java.sql.*;
import java.util.Scanner;

class Department {
    private int departmentId;
    private String departmentName;

    Department(int departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}

class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;
    private Department department;

    Employee(int employeeId, String employeeName,
             double salary, Department department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }

    public double calculateBonus() {
        return salary * 0.05;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " +
                           department.getDepartmentName());
        System.out.println("Bonus: " + calculateBonus());
    }
}

class Developer extends Employee {

    Developer(int id, String name, double salary,
              Department department) {
        super(id, name, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}

class Tester extends Employee {

    Tester(int id, String name, double salary,
           Department department) {
        super(id, name, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.08;
    }
}

class Manager extends Employee {

    Manager(int id, String name, double salary,
            Department department) {
        super(id, name, salary, department);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company_db",
            "root",
            "bharath66143"
        );
    }
}

class EmployeeDAO {

    void addDepartment(Department d) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO departments VALUES (?, ?)"
        );

        ps.setInt(1, d.getDepartmentId());
        ps.setString(2, d.getDepartmentName());

        ps.executeUpdate();

        System.out.println("Department added successfully");

        ps.close();
        con.close();
    }

    void addEmployee(Employee e, String employeeType)
            throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setDouble(3, e.getSalary());
        ps.setInt(4, e.getDepartment().getDepartmentId());
        ps.setString(5, employeeType);

        ps.executeUpdate();

        System.out.println("Employee added successfully");

        ps.close();
        con.close();
    }

    void displayEmployees() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT e.employeeId, e.employeeName, e.salary, " +
            "e.employeeType, d.departmentName " +
            "FROM employees e " +
            "JOIN departments d " +
            "ON e.departmentId = d.departmentId " +
            "ORDER BY d.departmentName"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("\n------------------------");
            System.out.println("Employee ID: " +
                               rs.getInt("employeeId"));
            System.out.println("Employee Name: " +
                               rs.getString("employeeName"));
            System.out.println("Salary: " +
                               rs.getDouble("salary"));
            System.out.println("Employee Type: " +
                               rs.getString("employeeType"));
            System.out.println("Department: " +
                               rs.getString("departmentName"));
        }

        rs.close();
        ps.close();
        con.close();
    }

    void searchEmployee(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT e.*, d.departmentName " +
            "FROM employees e " +
            "JOIN departments d " +
            "ON e.departmentId = d.departmentId " +
            "WHERE e.employeeId = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Employee ID: " +
                               rs.getInt("employeeId"));
            System.out.println("Employee Name: " +
                               rs.getString("employeeName"));
            System.out.println("Salary: " +
                               rs.getDouble("salary"));
            System.out.println("Department: " +
                               rs.getString("departmentName"));
            System.out.println("Employee Type: " +
                               rs.getString("employeeType"));
        } else {
            System.out.println("Employee not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    void displayBonuses() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT e.*, d.departmentName " +
            "FROM employees e " +
            "JOIN departments d " +
            "ON e.departmentId = d.departmentId"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("employeeId");
            String name = rs.getString("employeeName");
            double salary = rs.getDouble("salary");
            int departmentId = rs.getInt("departmentId");
            String departmentName = rs.getString("departmentName");
            String type = rs.getString("employeeType");

            Department d = new Department(
                departmentId, departmentName
            );

            Employee e;

            if (type.equalsIgnoreCase("Developer")) {
                e = new Developer(id, name, salary, d);
            } else if (type.equalsIgnoreCase("Tester")) {
                e = new Tester(id, name, salary, d);
            } else {
                e = new Manager(id, name, salary, d);
            }

            System.out.println("\nEmployee: " + name);
            System.out.println("Type: " + type);
            System.out.println("Bonus: " + e.calculateBonus());
        }

        rs.close();
        ps.close();
        con.close();
    }
}

public class D7T8 {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("1. Add Department");
        System.out.println("2. Add Developer");
        System.out.println("3. Add Tester");
        System.out.println("4. Add Manager");
        System.out.println("5. Display Employees");
        System.out.println("6. Search Employee");
        System.out.println("7. Display Employee Bonuses");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Department ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department Name: ");
            String name = sc.nextLine();

            Department d = new Department(id, name);
            dao.addDepartment(d);

        } else if (choice >= 2 && choice <= 4) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Enter Department ID: ");
            int departmentId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department Name: ");
            String departmentName = sc.nextLine();

            Department d = new Department(
                departmentId, departmentName
            );

            Employee e;
            String type;

            if (choice == 2) {
                e = new Developer(id, name, salary, d);
                type = "Developer";
            } else if (choice == 3) {
                e = new Tester(id, name, salary, d);
                type = "Tester";
            } else {
                e = new Manager(id, name, salary, d);
                type = "Manager";
            }

            dao.addEmployee(e, type);

        } else if (choice == 5) {
            dao.displayEmployees();

        } else if (choice == 6) {
            System.out.print("Enter Employee ID: ");
            dao.searchEmployee(sc.nextInt());

        } else if (choice == 7) {
            dao.displayBonuses();

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
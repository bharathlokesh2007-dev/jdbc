import java.sql.*;
import java.util.Scanner;

class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Patient extends Person {
    private int patientId;
    private String disease;
    private String doctorName;
    private double consultationFee;

    Patient(int id, String name, int age, String disease,
            String doctorName, double fee) {
        super(name, age);
        this.patientId = id;
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = fee;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDisease() {
        return disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        super.displayDetails();
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

class Doctor extends Person {
    private String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/hospital",
                "root",
                "123457689121@Abhi"
        );
    }
}

class PatientDAO {

    void registerPatient(Patient p) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)"
        );

        ps.setInt(1, p.getPatientId());
        ps.setString(2, p.getName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getDisease());
        ps.setString(5, p.getDoctorName());
        ps.setDouble(6, p.getConsultationFee());

        ps.executeUpdate();

        System.out.println("Patient registered successfully");

        ps.close();
        con.close();
    }

    void displayPatients() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM patients"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
            );

            p.displayDetails();
            System.out.println("--------------------");
        }

        rs.close();
        ps.close();
        con.close();
    }

    void searchPatient(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM patients WHERE patientId = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
            );

            p.displayDetails();
        } else {
            System.out.println("Patient not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    void updateDoctor(int id, String doctorName) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE patients SET doctorName = ? WHERE patientId = ?"
        );

        ps.setString(1, doctorName);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Doctor updated successfully");
        } else {
            System.out.println("Patient not found");
        }

        ps.close();
        con.close();
    }

    void deletePatient(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM patients WHERE patientId = ?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Patient deleted successfully");
        } else {
            System.out.println("Patient not found");
        }

        ps.close();
        con.close();
    }
}

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        System.out.println("1. Register Patient");
        System.out.println("2. Display Patients");
        System.out.println("3. Search Patient");
        System.out.println("4. Update Doctor");
        System.out.println("5. Delete Patient");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();

            System.out.print("Enter Doctor Name: ");
            String doctor = sc.nextLine();

            System.out.print("Enter Consultation Fee: ");
            double fee = sc.nextDouble();

            Patient p = new Patient(
                    id, name, age, disease, doctor, fee
            );

            dao.registerPatient(p);

        } else if (choice == 2) {
            dao.displayPatients();

        } else if (choice == 3) {
            System.out.print("Enter Patient ID: ");
            dao.searchPatient(sc.nextInt());

        } else if (choice == 4) {
            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Doctor Name: ");
            String doctor = sc.nextLine();

            dao.updateDoctor(id, doctor);

        } else if (choice == 5) {
            System.out.print("Enter Patient ID: ");
            dao.deletePatient(sc.nextInt());

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
import java.sql.*;
import java.util.Scanner;

public class D6T10 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE IF NOT EXISTS patients(" +
                    "patient_id INT PRIMARY KEY, " +
                    "patient_name VARCHAR(100), " +
                    "age INT, " +
                    "disease VARCHAR(100), " +
                    "doctor_name VARCHAR(100))";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT INTO patients(patient_id, patient_name, age, disease, doctor_name) " +
                    "VALUES(?,?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(insert);

            ps1.setInt(1, 101);
            ps1.setString(2, "Ravi");
            ps1.setInt(3, 35);
            ps1.setString(4, "Fever");
            ps1.setString(5, "Dr. Kumar");

            ps1.executeUpdate();

            System.out.println("Patient registered successfully");

            String display = "SELECT * FROM patients";

            PreparedStatement ps2 = con.prepareStatement(display);
            ResultSet rs = ps2.executeQuery();

            System.out.println("\nAll Registered Patients:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("patient_id") + " " +
                        rs.getString("patient_name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("disease") + " " +
                        rs.getString("doctor_name")
                );
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Patient ID: ");
            int id = sc.nextInt();

            String searchId =
                    "SELECT * FROM patients WHERE patient_id = ?";

            PreparedStatement ps3 =
                    con.prepareStatement(searchId);

            ps3.setInt(1, id);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {

                System.out.println(
                        rs3.getInt("patient_id") + " " +
                        rs3.getString("patient_name") + " " +
                        rs3.getInt("age") + " " +
                        rs3.getString("disease") + " " +
                        rs3.getString("doctor_name")
                );

            } else {

                System.out.println("Patient not found");
            }

            sc.nextLine();

            System.out.print("\nEnter Disease Name: ");
            String disease = sc.nextLine();

            String searchDisease =
                    "SELECT * FROM patients WHERE disease = ?";

            PreparedStatement ps4 =
                    con.prepareStatement(searchDisease);

            ps4.setString(1, disease);

            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nPatients With Disease:");

            while (rs4.next()) {

                System.out.println(
                        rs4.getInt("patient_id") + " " +
                        rs4.getString("patient_name") + " " +
                        rs4.getString("doctor_name")
                );
            }

            System.out.print("\nEnter Patient ID to Update Doctor: ");
            int updateId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Doctor Name: ");
            String doctor = sc.nextLine();

            String update =
                    "UPDATE patients SET doctor_name = ? WHERE patient_id = ?";

            PreparedStatement ps5 =
                    con.prepareStatement(update);

            ps5.setString(1, doctor);
            ps5.setInt(2, updateId);

            ps5.executeUpdate();

            System.out.println("Doctor updated successfully");

            System.out.print("\nEnter Patient ID to Delete: ");
            int deleteId = sc.nextInt();

            String delete =
                    "DELETE FROM patients WHERE patient_id = ?";

            PreparedStatement ps6 =
                    con.prepareStatement(delete);

            ps6.setInt(1, deleteId);

            int rows = ps6.executeUpdate();

            if (rows > 0) {

                System.out.println("Patient record deleted successfully");

            } else {

                System.out.println("Patient not found");
            }

            sc.nextLine();

            System.out.print("\nEnter Doctor Name: ");
            String doctorName = sc.nextLine();

            String doctorPatients =
                    "SELECT * FROM patients WHERE doctor_name = ?";

            PreparedStatement ps7 =
                    con.prepareStatement(doctorPatients);

            ps7.setString(1, doctorName);

            ResultSet rs7 = ps7.executeQuery();

            System.out.println("\nPatients Assigned To Doctor:");

            while (rs7.next()) {

                System.out.println(
                        rs7.getInt("patient_id") + " " +
                        rs7.getString("patient_name") + " " +
                        rs7.getString("disease")
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
import java.sql.*;
import java.util.Scanner;

abstract class Vehicle {
    private int vehicleId;
    private String vehicleName;
    private String vehicleType;
    private double rentPerDay;
    private String availability;

    Vehicle(int vehicleId, String vehicleName, String vehicleType,
            double rentPerDay, String availability) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.availability = availability;
    }

    int getVehicleId() {
        return vehicleId;
    }

    String getVehicleName() {
        return vehicleName;
    }

    String getVehicleType() {
        return vehicleType;
    }

    double getRentPerDay() {
        return rentPerDay;
    }

    String getAvailability() {
        return availability;
    }

    abstract double calculateRent(int days);

    void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Availability: " + availability);
    }
}

class Car extends Vehicle {
    Car(int id, String name, double rent, String availability) {
        super(id, name, "Car", rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}

class Bike extends Vehicle {
    Bike(int id, String name, double rent, String availability) {
        super(id, name, "Bike", rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}

class Truck extends Vehicle {
    Truck(int id, String name, double rent, String availability) {
        super(id, name, "Truck", rent, availability);
    }

    @Override
    double calculateRent(int days) {
        return getRentPerDay() * days + 500;
    }
}

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3030/rental_db";
            String username = "root";
            String password = "bharath66143";

            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}

class VehicleDAO {
    Connection con = DBConnection.getConnection();

    void addVehicle(Vehicle v) {
        try {
            String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, v.getVehicleId());
            ps.setString(2, v.getVehicleName());
            ps.setString(3, v.getVehicleType());
            ps.setDouble(4, v.getRentPerDay());
            ps.setString(5, v.getAvailability());

            ps.executeUpdate();

            System.out.println("Vehicle added successfully");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayAvailableVehicles() {
        try {
            String sql = "SELECT * FROM vehicles WHERE availability = 'Available'";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println("\n--------------------");

                Vehicle v = createVehicle(rs);
                v.displayDetails();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void searchVehicle(int id) {
        try {
            String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Vehicle v = createVehicle(rs);
                v.displayDetails();
            } else {
                System.out.println("Vehicle not found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void updateAvailability(int id, String availability) {
        try {
            String sql = "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, availability);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Availability updated successfully");
            } else {
                System.out.println("Vehicle ID not found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void calculateRentalCharges(int id, int days) {
        try {
            String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Vehicle v = createVehicle(rs);

                System.out.println("Vehicle Name: " + v.getVehicleName());
                System.out.println("Rental Days: " + days);
                System.out.println("Total Rent: " + v.calculateRent(days));
            } else {
                System.out.println("Vehicle not found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    Vehicle createVehicle(ResultSet rs) throws SQLException {
        int id = rs.getInt("vehicleId");
        String name = rs.getString("vehicleName");
        double rent = rs.getDouble("rentPerDay");
        String availability = rs.getString("availability");
        String type = rs.getString("vehicleType");

        if (type.equalsIgnoreCase("Car")) {
            return new Car(id, name, rent, availability);
        } else if (type.equalsIgnoreCase("Bike")) {
            return new Bike(id, name, rent, availability);
        } else {
            return new Truck(id, name, rent, availability);
        }
    }
}

public class D7T10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        while (true) {
            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Bike");
            System.out.println("3. Add Truck");
            System.out.println("4. Display Available Vehicles");
            System.out.println("5. Search Vehicle");
            System.out.println("6. Rent Vehicle");
            System.out.println("7. Calculate Rental Charges");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                case 2:
                case 3:
                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = sc.nextDouble();

                    Vehicle v;

                    if (choice == 1) {
                        v = new Car(id, name, rent, "Available");
                    } else if (choice == 2) {
                        v = new Bike(id, name, rent, "Available");
                    } else {
                        v = new Truck(id, name, rent, "Available");
                    }

                    dao.addVehicle(v);
                    break;

                case 4:
                    dao.displayAvailableVehicles();
                    break;

                case 5:
                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();

                    dao.searchVehicle(searchId);
                    break;

                case 6:
                    System.out.print("Enter Vehicle ID: ");
                    int rentId = sc.nextInt();

                    dao.updateAvailability(rentId, "Rented");
                    break;

                case 7:
                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();

                    System.out.print("Enter Rental Days: ");
                    int days = sc.nextInt();

                    dao.calculateRentalCharges(vehicleId, days);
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
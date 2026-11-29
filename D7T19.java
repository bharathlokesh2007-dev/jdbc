import java.sql.*;
import java.util.*;

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/order_db";
            String username = "root";
            String password = "bharath66143";

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully");
            return con;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}

class Order {
    int orderId;
    String customerName;
    String productName;
    double totalAmount;
    String orderStatus;

    Order(int orderId, String customerName, String productName,
          double totalAmount, String orderStatus) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    void display() {
        System.out.println(orderId + " | " + customerName + " | " +
                           productName + " | ₹" + totalAmount + " | " +
                           orderStatus);
    }
}

class OrderDAO {
    Connection con = DBConnection.getConnection();

    LinkedHashMap<Integer, Order> orderMap = new LinkedHashMap<>();
    LinkedList<Order> pendingOrders = new LinkedList<>();

    void loadOrders() {
        try {
            String sql = "SELECT * FROM orders";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            orderMap.clear();
            pendingOrders.clear();

            while (rs.next()) {
                int id = rs.getInt("order_id");
                String customer = rs.getString("customer_name");
                String product = rs.getString("product_name");
                double amount = rs.getDouble("total_amount");
                String status = rs.getString("order_status");

                Order o = new Order(id, customer, product, amount, status);

                orderMap.put(id, o);

                if (status.equalsIgnoreCase("Pending")) {
                    pendingOrders.add(o);
                }
            }

            System.out.println("Orders loaded successfully");

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayOrders() {
        System.out.println("\nAll Orders:");

        for (Order o : orderMap.values()) {
            o.display();
        }
    }

    void displayPendingOrders() {
        System.out.println("\nPending Orders:");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders");
            return;
        }

        for (Order o : pendingOrders) {
            o.display();
        }
    }

    void processFirstOrder() {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders to process");
            return;
        }

        Order o = pendingOrders.peekFirst();

        try {
            String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Processed");
            ps.setInt(2, o.orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                pendingOrders.removeFirst();

                o.orderStatus = "Processed";
                orderMap.put(o.orderId, o);

                System.out.println("Order processed successfully");
                o.display();
            } else {
                System.out.println("Order not found in database");
            }

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void addOrder(int id, String customer, String product, double amount) {
        try {
            String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, customer);
            ps.setString(3, product);
            ps.setDouble(4, amount);
            ps.setString(5, "Pending");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                Order o = new Order(id, customer, product, amount, "Pending");

                orderMap.put(id, o);
                pendingOrders.add(o);

                System.out.println("Order added successfully");
            }

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void deleteOrder(int id) {
        try {
            String sql = "DELETE FROM orders WHERE order_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                orderMap.remove(id);

                pendingOrders.removeIf(o -> o.orderId == id);

                System.out.println("Order deleted successfully");
            } else {
                System.out.println("Order not found");
            }

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayRemainingPendingOrders() {
        System.out.println("\nRemaining Pending Orders:");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders");
            return;
        }

        for (Order o : pendingOrders) {
            o.display();
        }
    }
}

public class D7T19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        OrderDAO dao = new OrderDAO();

        if (dao.con == null) {
            System.out.println("Database connection failed");
            return;
        }

        dao.loadOrders();

        while (true) {
            System.out.println("\n===== ONLINE ORDER MANAGEMENT =====");
            System.out.println("1. Display All Orders");
            System.out.println("2. Display Pending Orders");
            System.out.println("3. Process First Pending Order");
            System.out.println("4. Add New Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Display Remaining Pending Orders");
            System.out.println("7. Reload Orders");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.displayOrders();
                    break;

                case 2:
                    dao.displayPendingOrders();
                    break;

                case 3:
                    dao.processFirstOrder();
                    break;

                case 4:
                    System.out.print("Enter Order ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customer = sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String product = sc.nextLine();

                    System.out.print("Enter Total Amount: ");
                    double amount = sc.nextDouble();

                    dao.addOrder(id, customer, product, amount);
                    break;

                case 5:
                    System.out.print("Enter Order ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteOrder(deleteId);
                    break;

                case 6:
                    dao.displayRemainingPendingOrders();
                    break;

                case 7:
                    dao.loadOrders();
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
import java.sql.*;
import java.util.Scanner;

class Customer {
    private int customerId;
    private String customerName;
    private String email;

    Customer(int customerId, String customerName, String email) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

class Product {
    private int productId;
    private String productName;
    private double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Order {
    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;

    Order(int orderId, Customer customer, Product product, int quantity) {
        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = product.getPrice() * quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}

class DBConnection {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shopping_db",
            "root",
            "bharath66143"
        );
    }
}

class ShoppingDAO {

    void addCustomer(Customer c) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO customers VALUES (?, ?, ?)"
        );

        ps.setInt(1, c.getCustomerId());
        ps.setString(2, c.getCustomerName());
        ps.setString(3, c.getEmail());

        ps.executeUpdate();

        System.out.println("Customer added successfully");

        ps.close();
        con.close();
    }

    void addProduct(Product p) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO products VALUES (?, ?, ?)"
        );

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();

        System.out.println("Product added successfully");

        ps.close();
        con.close();
    }

    void createOrder(Order o) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO orders " +
            "(customerId, productId, quantity, totalAmount) " +
            "VALUES (?, ?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS
        );

        ps.setInt(1, o.getCustomer().getCustomerId());
        ps.setInt(2, o.getProduct().getProductId());
        ps.setInt(3, o.getQuantity());
        ps.setDouble(4, o.getTotalAmount());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            System.out.println("Order created successfully");
            System.out.println("Order ID: " + rs.getInt(1));
            System.out.println("Total Amount: " + o.getTotalAmount());
        }

        rs.close();
        ps.close();
        con.close();
    }

    void displayOrders() throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT o.orderId, c.customerName, p.productName, " +
            "o.quantity, o.totalAmount " +
            "FROM orders o " +
            "JOIN customers c ON o.customerId = c.customerId " +
            "JOIN products p ON o.productId = p.productId"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("\n------------------------");
            System.out.println("Order ID: " + rs.getInt("orderId"));
            System.out.println("Customer: " + rs.getString("customerName"));
            System.out.println("Product: " + rs.getString("productName"));
            System.out.println("Quantity: " + rs.getInt("quantity"));
            System.out.println("Total Amount: " + rs.getDouble("totalAmount"));
        }

        rs.close();
        ps.close();
        con.close();
    }
}

public class D7T7 {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        ShoppingDAO dao = new ShoppingDAO();

        System.out.println("1. Add Customer");
        System.out.println("2. Add Product");
        System.out.println("3. Create Order");
        System.out.println("4. Display Orders");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            Customer c = new Customer(id, name, email);

            dao.addCustomer(c);

        } else if (choice == 2) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();

            Product p = new Product(id, name, price);

            dao.addProduct(p);

        } else if (choice == 3) {
            System.out.print("Enter Order ID: ");
            int orderId = sc.nextInt();

            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();

            System.out.print("Enter Customer Email: ");
            String email = sc.nextLine();

            Customer c = new Customer(
                customerId, customerName, email
            );

            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();

            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();

            Product p = new Product(
                productId, productName, price
            );

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            Order o = new Order(
                orderId, c, p, quantity
            );

            dao.createOrder(o);

        } else if (choice == 4) {
            dao.displayOrders();

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
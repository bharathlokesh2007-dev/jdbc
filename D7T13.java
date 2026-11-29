import java.sql.*;
import java.util.HashSet;
import java.util.Scanner;

public class D7T13 {

    static class DBConnection {
        static Connection getConnection() {
            try {
                String url = "jdbc:mysql://localhost:3306/product_db";
                String username = "root";
                String password = "bharath66143";

                return DriverManager.getConnection(url, username, password);
            } catch (SQLException e) {
                System.out.println(e.getMessage());
                return null;
            }
        }
    }

    static class ProductDAO {
        Connection con = DBConnection.getConnection();

        HashSet<String> categories = new HashSet<>();

        void loadCategories() {
            try {
                String sql = "SELECT * FROM products";

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql);

                categories.clear();

                while (rs.next()) {
                    String category = rs.getString("category");
                    categories.add(category);
                }

                System.out.println("Categories loaded into HashSet");

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        void addProduct(int id, String name, String category, double price) {
            try {
                String sql = "INSERT INTO products VALUES (?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, category);
                ps.setDouble(4, price);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    categories.add(category);
                    System.out.println("Product added successfully");
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        void displayCategories() {
            System.out.println("Unique Categories:");

            for (String category : categories) {
                System.out.println(category);
            }
        }

        void searchCategory(String category) {
            if (categories.contains(category)) {
                System.out.println("Category exists");
            } else {
                System.out.println("Category does not exist");
            }
        }

        void addCategory(String category) {
            if (categories.add(category)) {
                System.out.println("Category added successfully");
            } else {
                System.out.println("Category already exists");
            }
        }

        void removeCategory(String category) {
            if (categories.remove(category)) {
                System.out.println("Category removed successfully");
            } else {
                System.out.println("Category not found");
            }
        }

        void totalCategories() {
            System.out.println("Total Unique Categories: " + categories.size());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ProductDAO dao = new ProductDAO();

        dao.loadCategories();

        while (true) {
            System.out.println("\n===== PRODUCT CATEGORY MANAGEMENT =====");
            System.out.println("1. Display Unique Categories");
            System.out.println("2. Search Category");
            System.out.println("3. Add Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Total Unique Categories");
            System.out.println("6. Add Product");
            System.out.println("7. Reload Categories");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.displayCategories();
                    break;

                case 2:
                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String searchCategory = sc.nextLine();

                    dao.searchCategory(searchCategory);
                    break;

                case 3:
                    sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    dao.addCategory(newCategory);
                    break;

                case 4:
                    sc.nextLine();

                    System.out.print("Enter Category to Remove: ");
                    String removeCategory = sc.nextLine();

                    dao.removeCategory(removeCategory);
                    break;

                case 5:
                    dao.totalCategories();
                    break;

                case 6:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    dao.addProduct(id, name, category, price);
                    break;

                case 7:
                    dao.loadCategories();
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
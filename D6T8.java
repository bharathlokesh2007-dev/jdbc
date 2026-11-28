import java.sql.*;
import java.util.Scanner;

public class D6T8 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_management";
        String user = "root";
        String password = "bharath66143";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String createTable =
                    "CREATE TABLE IF NOT EXISTS books(" +
                    "book_id INT PRIMARY KEY, " +
                    "book_name VARCHAR(100), " +
                    "author VARCHAR(100), " +
                    "category VARCHAR(50), " +
                    "available_copies INT)";

            PreparedStatement ps = con.prepareStatement(createTable);
            ps.executeUpdate();

            String insert =
                    "INSERT INTO books(book_id, book_name, author, category, available_copies) " +
                    "VALUES(?,?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(insert);

            ps1.setInt(1, 201);
            ps1.setString(2, "Java Programming");
            ps1.setString(3, "Bharath");
            ps1.setString(4, "Programming");
            ps1.setInt(5, 50);

            ps1.executeUpdate();

            System.out.println("Book added successfully");

            String display = "SELECT * FROM books";

            PreparedStatement ps2 = con.prepareStatement(display);
            ResultSet rs = ps2.executeQuery();

            System.out.println("\nAll Books:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("book_id") + " " +
                        rs.getString("book_name") + " " +
                        rs.getString("author") + " " +
                        rs.getString("category") + " " +
                        rs.getInt("available_copies")
                );
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Book ID: ");
            int id = sc.nextInt();

            String searchId =
                    "SELECT * FROM books WHERE book_id = ?";

            PreparedStatement ps3 =
                    con.prepareStatement(searchId);

            ps3.setInt(1, id);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {

                System.out.println(
                        rs3.getInt("book_id") + " " +
                        rs3.getString("book_name") + " " +
                        rs3.getString("author") + " " +
                        rs3.getString("category") + " " +
                        rs3.getInt("available_copies")
                );

            } else {

                System.out.println("Book not found");
            }

            sc.nextLine();

            System.out.print("\nEnter Author Name: ");
            String author = sc.nextLine();

            String searchAuthor =
                    "SELECT * FROM books WHERE author = ?";

            PreparedStatement ps4 =
                    con.prepareStatement(searchAuthor);

            ps4.setString(1, author);

            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nBooks By Author:");

            while (rs4.next()) {

                System.out.println(
                        rs4.getInt("book_id") + " " +
                        rs4.getString("book_name")
                );
            }

            System.out.print("\nEnter Category: ");
            String category = sc.nextLine();

            String searchCategory =
                    "SELECT * FROM books WHERE category = ?";

            PreparedStatement ps5 =
                    con.prepareStatement(searchCategory);

            ps5.setString(1, category);

            ResultSet rs5 = ps5.executeQuery();

            System.out.println("\nBooks In Category:");

            while (rs5.next()) {

                System.out.println(
                        rs5.getInt("book_id") + " " +
                        rs5.getString("book_name")
                );
            }

            System.out.print("\nEnter Book ID to Update Copies: ");
            int bid = sc.nextInt();

            System.out.print("Enter New Available Copies: ");
            int copies = sc.nextInt();

            String update =
                    "UPDATE books SET available_copies = ? " +
                    "WHERE book_id = ?";

            PreparedStatement ps6 =
                    con.prepareStatement(update);

            ps6.setInt(1, copies);
            ps6.setInt(2, bid);

            ps6.executeUpdate();

            System.out.println("Copies Updated Successfully");

            String zero =
                    "SELECT * FROM books " +
                    "WHERE available_copies = 0";

            PreparedStatement ps7 =
                    con.prepareStatement(zero);

            ResultSet rs7 = ps7.executeQuery();

            System.out.println("\nBooks With Zero Available Copies:");

            while (rs7.next()) {

                System.out.println(
                        rs7.getInt("book_id") + " " +
                        rs7.getString("book_name")
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
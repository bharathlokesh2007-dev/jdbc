import java.sql.*;
import java.util.*;

class DBConnection {
    static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/library_db";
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

class Book {
    int bookId;
    String bookName;
    String author;
    String category;
    int availableCopies;

    Book(int bookId, String bookName, String author,
         String category, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.availableCopies = availableCopies;
    }

    void display() {
        System.out.println(bookId + " | " + bookName + " | " +
                           author + " | " + category + " | " +
                           availableCopies);
    }
}

class BookDAO {
    Connection con = DBConnection.getConnection();

    ArrayList<Book> bookList = new ArrayList<>();
    HashSet<String> authors = new HashSet<>();

    void loadBooks() {
        try {
            String sql = "SELECT * FROM books";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            bookList.clear();
            authors.clear();

            while (rs.next()) {
                int id = rs.getInt("book_id");
                String name = rs.getString("book_name");
                String author = rs.getString("author");
                String category = rs.getString("category");
                int copies = rs.getInt("available_copies");

                Book b = new Book(id, name, author, category, copies);

                bookList.add(b);
                authors.add(author);
            }

            System.out.println("Books loaded successfully");

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void displayBooks() {
        System.out.println("\nAll Books:");

        for (Book b : bookList) {
            b.display();
        }
    }

    void displayAuthors() {
        System.out.println("\nUnique Authors:");

        for (String author : authors) {
            System.out.println(author);
        }
    }

    void searchBook(int id) {
        for (Book b : bookList) {
            if (b.bookId == id) {
                System.out.println("Book Found:");
                b.display();
                return;
            }
        }

        System.out.println("Book not found");
    }

    void displayByCategory(String category) {
        System.out.println("\nBooks in Category: " + category);

        boolean found = false;

        for (Book b : bookList) {
            if (b.category.equalsIgnoreCase(category)) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found in this category");
        }
    }

    void updateCopies(int id, int copies) {
        try {
            String sql = "UPDATE books SET available_copies = ? WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, copies);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (Book b : bookList) {
                    if (b.bookId == id) {
                        b.availableCopies = copies;
                    }
                }

                System.out.println("Available copies updated successfully");
            } else {
                System.out.println("Book not found");
            }

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    void deleteBook(int id) {
        try {
            String sql = "DELETE FROM books WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                bookList.removeIf(b -> b.bookId == id);

                authors.clear();

                for (Book b : bookList) {
                    authors.add(b.author);
                }

                System.out.println("Book deleted successfully");
            } else {
                System.out.println("Book not found");
            }

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

public class D7T18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BookDAO dao = new BookDAO();

        if (dao.con == null) {
            System.out.println("Database connection failed");
            return;
        }

        dao.loadBooks();

        while (true) {
            System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Display Unique Authors");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Display Books by Category");
            System.out.println("5. Update Available Copies");
            System.out.println("6. Delete Book");
            System.out.println("7. Reload Books");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.displayBooks();
                    break;

                case 2:
                    dao.displayAuthors();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    dao.searchBook(searchId);
                    break;

                case 4:
                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    dao.displayByCategory(category);
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    dao.updateCopies(id, copies);
                    break;

                case 6:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteBook(deleteId);
                    break;

                case 7:
                    dao.loadBooks();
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
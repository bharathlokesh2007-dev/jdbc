import java.sql.*;
import java.util.Scanner;

public class D7T5 {

    static abstract class LibraryMember {
        private int memberId;
        private String memberName;

        LibraryMember(int memberId, String memberName) {
            this.memberId = memberId;
            this.memberName = memberName;
        }

        public int getMemberId() {
            return memberId;
        }

        public String getMemberName() {
            return memberName;
        }

        public abstract int calculateBorrowLimit();

        public abstract String getMemberType();
    }

    static class StudentMember extends LibraryMember {

        StudentMember(int memberId, String memberName) {
            super(memberId, memberName);
        }

        @Override
        public int calculateBorrowLimit() {
            return 3;
        }

        @Override
        public String getMemberType() {
            return "Student";
        }
    }

    static class FacultyMember extends LibraryMember {

        FacultyMember(int memberId, String memberName) {
            super(memberId, memberName);
        }

        @Override
        public int calculateBorrowLimit() {
            return 5;
        }

        @Override
        public String getMemberType() {
            return "Faculty";
        }
    }

    static class Book {
        private int bookId;
        private String bookName;
        private String author;
        private int availableCopies;

        Book(String bookName, String author, int availableCopies) {
            this.bookName = bookName;
            this.author = author;
            this.availableCopies = availableCopies;
        }

        public int getBookId() {
            return bookId;
        }

        public String getBookName() {
            return bookName;
        }

        public String getAuthor() {
            return author;
        }

        public int getAvailableCopies() {
            return availableCopies;
        }
    }

    static class LibraryDAO {

        private Connection getConnection() throws SQLException {
            String url = "jdbc:mysql://localhost:3306/college_library";
            String username = "root";
            String password = "bharath66143";

            return DriverManager.getConnection(url, username, password);
        }

        public void createTables() throws SQLException {
            try (Connection con = getConnection();
                 Statement st = con.createStatement()) {

                st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS books (" +
                    "bookId INT AUTO_INCREMENT PRIMARY KEY, " +
                    "bookName VARCHAR(100) NOT NULL, " +
                    "author VARCHAR(100) NOT NULL, " +
                    "availableCopies INT NOT NULL)"
                );

                st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS members (" +
                    "memberId INT AUTO_INCREMENT PRIMARY KEY, " +
                    "memberName VARCHAR(100) NOT NULL, " +
                    "memberType VARCHAR(30) NOT NULL)"
                );

                st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS borrow_records (" +
                    "borrowId INT AUTO_INCREMENT PRIMARY KEY, " +
                    "memberId INT NOT NULL, " +
                    "bookId INT NOT NULL, " +
                    "returned BOOLEAN NOT NULL DEFAULT FALSE, " +
                    "issuedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "returnedAt TIMESTAMP NULL DEFAULT NULL, " +
                    "FOREIGN KEY (memberId) REFERENCES members(memberId), " +
                    "FOREIGN KEY (bookId) REFERENCES books(bookId))"
                );
            }
        }

        public void addBook(Book book) throws SQLException {
            String sql =
                "INSERT INTO books(bookName, author, availableCopies) " +
                "VALUES(?, ?, ?)";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, book.getBookName());
                ps.setString(2, book.getAuthor());
                ps.setInt(3, book.getAvailableCopies());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        System.out.println("Book added successfully.");
                        System.out.println("Book ID: " + rs.getInt(1));
                    }
                }
            }
        }

        public void viewBooks(boolean availableOnly) throws SQLException {
            String sql = "SELECT * FROM books";

            if (availableOnly) {
                sql += " WHERE availableCopies > 0";
            }

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\nBOOK DETAILS");
                System.out.println("---------------------------------------------");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Book ID: " + rs.getInt("bookId"));
                    System.out.println("Book Name: " + rs.getString("bookName"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Available Copies: " +
                                       rs.getInt("availableCopies"));
                    System.out.println("---------------------------------------------");
                }

                if (!found) {
                    System.out.println("No books found.");
                }
            }
        }

        public void searchBook(int bookId) throws SQLException {
            String sql = "SELECT * FROM books WHERE bookId = ?";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, bookId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("\nBook ID: " + rs.getInt("bookId"));
                        System.out.println("Book Name: " + rs.getString("bookName"));
                        System.out.println("Author: " + rs.getString("author"));
                        System.out.println("Available Copies: " +
                                           rs.getInt("availableCopies"));
                    } else {
                        System.out.println("Book not found.");
                    }
                }
            }
        }

        public void registerMember(LibraryMember member) throws SQLException {
            String sql =
                "INSERT INTO members(memberName, memberType) VALUES(?, ?)";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, member.getMemberName());
                ps.setString(2, member.getMemberType());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        System.out.println("Member registered successfully.");
                        System.out.println("Member ID: " + rs.getInt(1));
                        System.out.println("Borrow Limit: " +
                                           member.calculateBorrowLimit());
                    }
                }
            }
        }

        public void viewMembers() throws SQLException {
            String sql = "SELECT * FROM members";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\nMEMBER DETAILS");
                System.out.println("---------------------------------------------");

                while (rs.next()) {
                    int id = rs.getInt("memberId");
                    String name = rs.getString("memberName");
                    String type = rs.getString("memberType");

                    LibraryMember member = createMember(id, name, type);

                    System.out.println("Member ID: " + id);
                    System.out.println("Member Name: " + name);
                    System.out.println("Member Type: " + type);
                    System.out.println("Borrow Limit: " +
                                       member.calculateBorrowLimit());
                    System.out.println("---------------------------------------------");
                }
            }
        }

        private LibraryMember createMember(
                int id, String name, String type) {

            if (type.equalsIgnoreCase("Faculty")) {
                return new FacultyMember(id, name);
            }

            return new StudentMember(id, name);
        }

        public void issueBook(int memberId, int bookId) throws SQLException {
            try (Connection con = getConnection()) {
                con.setAutoCommit(false);

                try {
                    String memberSql =
                        "SELECT memberName, memberType FROM members " +
                        "WHERE memberId = ?";

                    String memberName;
                    String memberType;

                    try (PreparedStatement ps =
                             con.prepareStatement(memberSql)) {

                        ps.setInt(1, memberId);

                        try (ResultSet rs = ps.executeQuery()) {
                            if (!rs.next()) {
                                System.out.println("Member not found.");
                                con.rollback();
                                return;
                            }

                            memberName = rs.getString("memberName");
                            memberType = rs.getString("memberType");
                        }
                    }

                    LibraryMember member =
                        createMember(memberId, memberName, memberType);

                    String countSql =
                        "SELECT COUNT(*) FROM borrow_records " +
                        "WHERE memberId = ? AND returned = FALSE";

                    int borrowedCount;

                    try (PreparedStatement ps =
                             con.prepareStatement(countSql)) {

                        ps.setInt(1, memberId);

                        try (ResultSet rs = ps.executeQuery()) {
                            rs.next();
                            borrowedCount = rs.getInt(1);
                        }
                    }

                    if (borrowedCount >= member.calculateBorrowLimit()) {
                        System.out.println("Borrow limit reached.");
                        con.rollback();
                        return;
                    }

                    String updateBookSql =
                        "UPDATE books SET availableCopies = " +
                        "availableCopies - 1 " +
                        "WHERE bookId = ? AND availableCopies > 0";

                    int updated;

                    try (PreparedStatement ps =
                             con.prepareStatement(updateBookSql)) {

                        ps.setInt(1, bookId);
                        updated = ps.executeUpdate();
                    }

                    if (updated == 0) {
                        System.out.println(
                            "Book not found or no copies available.");
                        con.rollback();
                        return;
                    }

                    String insertSql =
                        "INSERT INTO borrow_records(memberId, bookId) " +
                        "VALUES(?, ?)";

                    try (PreparedStatement ps =
                             con.prepareStatement(insertSql)) {

                        ps.setInt(1, memberId);
                        ps.setInt(2, bookId);
                        ps.executeUpdate();
                    }

                    con.commit();
                    System.out.println("Book issued successfully.");

                } catch (SQLException e) {
                    con.rollback();
                    throw e;
                } finally {
                    con.setAutoCommit(true);
                }
            }
        }

        public void returnBook(int memberId, int bookId)
                throws SQLException {

            try (Connection con = getConnection()) {
                con.setAutoCommit(false);

                try {
                    String findSql =
                        "SELECT borrowId FROM borrow_records " +
                        "WHERE memberId = ? AND bookId = ? " +
                        "AND returned = FALSE " +
                        "ORDER BY borrowId LIMIT 1";

                    int borrowId;

                    try (PreparedStatement ps =
                             con.prepareStatement(findSql)) {

                        ps.setInt(1, memberId);
                        ps.setInt(2, bookId);

                        try (ResultSet rs = ps.executeQuery()) {
                            if (!rs.next()) {
                                System.out.println(
                                    "No active issue record found.");
                                con.rollback();
                                return;
                            }

                            borrowId = rs.getInt("borrowId");
                        }
                    }

                    String returnSql =
                        "UPDATE borrow_records SET returned = TRUE, " +
                        "returnedAt = CURRENT_TIMESTAMP " +
                        "WHERE borrowId = ?";

                    try (PreparedStatement ps =
                             con.prepareStatement(returnSql)) {

                        ps.setInt(1, borrowId);
                        ps.executeUpdate();
                    }

                    String updateBookSql =
                        "UPDATE books SET availableCopies = " +
                        "availableCopies + 1 WHERE bookId = ?";

                    try (PreparedStatement ps =
                             con.prepareStatement(updateBookSql)) {

                        ps.setInt(1, bookId);
                        ps.executeUpdate();
                    }

                    con.commit();
                    System.out.println("Book returned successfully.");

                } catch (SQLException e) {
                    con.rollback();
                    throw e;
                } finally {
                    con.setAutoCommit(true);
                }
            }
        }
    }

    static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        try {
            dao.createTables();
            System.out.println("Library database connected.");
        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            System.out.println(e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Register Student Member");
            System.out.println("4. Register Faculty Member");
            System.out.println("5. View All Members");
            System.out.println("6. Search Book");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Display Available Books");
            System.out.println("0. Exit");

            int choice = readInt(sc, "Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter book name: ");
                        String bookName = sc.nextLine();

                        System.out.print("Enter author: ");
                        String author = sc.nextLine();

                        int copies = readInt(sc, "Enter available copies: ");

                        if (copies < 0) {
                            System.out.println("Copies cannot be negative.");
                            break;
                        }

                        dao.addBook(new Book(bookName, author, copies));
                        break;

                    case 2:
                        dao.viewBooks(false);
                        break;

                    case 3:
                        System.out.print("Enter student name: ");
                        String studentName = sc.nextLine();

                        dao.registerMember(
                            new StudentMember(0, studentName));
                        break;

                    case 4:
                        System.out.print("Enter faculty name: ");
                        String facultyName = sc.nextLine();

                        dao.registerMember(
                            new FacultyMember(0, facultyName));
                        break;

                    case 5:
                        dao.viewMembers();
                        break;

                    case 6:
                        int searchId = readInt(sc, "Enter book ID: ");
                        dao.searchBook(searchId);
                        break;

                    case 7:
                        int issueMemberId =
                            readInt(sc, "Enter member ID: ");

                        int issueBookId =
                            readInt(sc, "Enter book ID: ");

                        dao.issueBook(issueMemberId, issueBookId);
                        break;

                    case 8:
                        int returnMemberId =
                            readInt(sc, "Enter member ID: ");

                        int returnBookId =
                            readInt(sc, "Enter book ID: ");

                        dao.returnBook(returnMemberId, returnBookId);
                        break;

                    case 9:
                        dao.viewBooks(true);
                        break;

                    case 0:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }
}
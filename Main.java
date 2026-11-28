import java.sql.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql//localhost:3306/college_management";
        String username = "root";
        String password = "bharath66143";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            int a = sc.nextInt();
            String b = sc.nextLine();
            int c = sc.nextInt();
            String d = sc.nextLine();
            String e = sc.nextLine();
            String query = "Insert into student values(?,'?','?','?','?')";
            PreparedStatement ps =con.prepareStatement(query);
            ps.setInt(1, a);
            ps.setString(2, b);
            ps.setInt(3, c);
            ps.setString(4, d);
            ps.setString(5, e);
            ps.executeUpdate();

        }
        catch(Exception e)
        {
            System.out.println("Error!");
        }
        

    }
}

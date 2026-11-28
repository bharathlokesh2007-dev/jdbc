import java.sql.*;
import java.util.*;
class app
{
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
            //url
            String url = "jdbc:mysql://localhost:3306/stu_id";
            //username
            String username = "root";
            //password
            String password = "bharath66143";
            //establish connection
           try{
             Connection con = DriverManager.getConnection(url,username,password);
             System.out.println("Database connected!..");

            // String query = "Insert into students values(101,'saran','cse','24')";
             //Statement st = con.createStatement();
             //st.executeUpdate(query);
             char ch;
            do{
             int a = sc.nextInt();
             String b = sc.next();
             String c = sc.next();
             int d = sc.nextInt();
             String query = "Insert into students values(?,?,?,?)";
             PreparedStatement ps = con.prepareStatement(query);
             ps.setInt(1,a);
             ps.setString(2, b);
             ps.setString(3, c);
             ps.setInt(4, d);
             ps.executeUpdate();
             System.out.println("do you want to insert(Y/N)");
             ch = sc.next().charAt(0);

            }while(ch == 'Y');
           }
           catch(Exception e)
           {
            System.out.println("Error!");
           }


    }
}
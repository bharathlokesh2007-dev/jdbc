import java.sql.*;
import java.util.Scanner;

public class D6T16{
    public static void main(String[]args){
        String url="jdbc:mysql://localhost:3306/college_management";
        String user="root";
        String password="bharath66143";
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String createTable=
                    "CREATE TABLE users("+
                    "user_id INT PRIMARY KEY AUTO_INCREMENT,"+
                    "username VARCHAR(50) UNIQUE,"+
                    "password VARCHAR(255),"+
                    "email VARCHAR(100))";
            PreparedStatement ps=con.prepareStatement(createTable);
            ps.executeUpdate();
            Scanner sc=new Scanner(System.in);
            System.out.println("1.Register");
            System.out.println("2.Login");
            System.out.print("Enter Choice:");
            int choice=sc.nextInt();
            if(choice==1){
                System.out.print("Enter Username:");
                String username=sc.next();
                System.out.print("Enter Password:");
                String pass=sc.next();
                System.out.print("Enter Email:");
                String email=sc.next();
                String insert="INSERT INTO users(username,password,email) VALUES(?,?,?)";
                PreparedStatement ps1=con.prepareStatement(insert);
                ps1.setString(1,username);
                ps1.setString(2,pass);
                ps1.setString(3,email);
                ps1.executeUpdate();
                System.out.println("Registration Successful");
            }else if(choice==2){
                System.out.print("Enter Username:");
                String username=sc.next();
                System.out.print("Enter Password:");
                String pass=sc.next();
                String login="SELECT * FROM users WHERE username=? AND password=?";
                PreparedStatement ps2=con.prepareStatement(login);
                ps2.setString(1,username);
                ps2.setString(2,pass);
                ResultSet rs=ps2.executeQuery();
                if(rs.next()){
                    System.out.println("Login Successful");
                }else{
                    System.out.println("Invalid Username or Password");
                }
            }else{
                System.out.println("Invalid Choice");
            }
            con.close();
            sc.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
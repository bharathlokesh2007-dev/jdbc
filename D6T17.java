import java.sql.*;
import java.util.Scanner;

public class D6T17{
    public static void main(String[]args){
        String url="jdbc:mysql://localhost:3306/college_management";
        String user="root";
        String password="bharath66143";
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String createTable="CREATE TABLE customers_data("+
                    "customer_id INT PRIMARY KEY,"+
                    "customer_name VARCHAR(100),"+
                    "email VARCHAR(100),"+
                    "phone VARCHAR(15))";
            PreparedStatement ps=con.prepareStatement(createTable);
            ps.executeUpdate();
            String insert="INSERT INTO customers_data VALUES"+
                    "(1,'Ravi','ravi@gmail.com','9876543210'),"+
                    "(2,'Suresh','suresh@gmail.com','9876543211'),"+
                    "(3,'Kiran','kiran@gmail.com','9876543212'),"+
                    "(4,'Arun','arun@gmail.com','9876543213'),"+
                    "(5,'Priya','priya@gmail.com','9876543214'),"+
                    "(6,'Manoj','manoj@gmail.com','9876543215'),"+
                    "(7,'Divya','divya@gmail.com','9876543216'),"+
                    "(8,'Anil','anil@gmail.com','9876543217'),"+
                    "(9,'Sneha','sneha@gmail.com','9876543218'),"+
                    "(10,'Vijay','vijay@gmail.com','9876543219')";
            PreparedStatement ps1=con.prepareStatement(insert);
            ps1.executeUpdate();
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter Customer ID:");
            int id=sc.nextInt();
            String search="SELECT * FROM customers_data WHERE customer_id=?";
            PreparedStatement ps2=con.prepareStatement(search);
            ps2.setInt(1,id);
            ResultSet rs=ps2.executeQuery();
            if(rs.next()){
                System.out.println("Customer Name:"+rs.getString("customer_name"));
                System.out.println("Existing Email:"+rs.getString("email"));
                System.out.println("Existing Phone:"+rs.getString("phone"));
                System.out.print("Enter New Email:");
                String email=sc.next();
                System.out.print("Enter New Phone:");
                String phone=sc.next();
                String update="UPDATE customers_data SET email=?,phone=? WHERE customer_id=?";
                PreparedStatement ps3=con.prepareStatement(update);
                ps3.setString(1,email);
                ps3.setString(2,phone);
                ps3.setInt(3,id);
                ps3.executeUpdate();
                System.out.println("Customer Details Updated Successfully");
                String display="SELECT * FROM customers_data WHERE customer_id=?";
                PreparedStatement ps4=con.prepareStatement(display);
                ps4.setInt(1,id);
                ResultSet rs1=ps4.executeQuery();
                if(rs1.next()){
                    System.out.println("Updated Customer Details:");
                    System.out.println("Customer ID:"+rs1.getInt("customer_id"));
                    System.out.println("Customer Name:"+rs1.getString("customer_name"));
                    System.out.println("Email:"+rs1.getString("email"));
                    System.out.println("Phone:"+rs1.getString("phone"));
                }
            }else{
                System.out.println("Customer Not Found");
            }
            con.close();
            sc.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
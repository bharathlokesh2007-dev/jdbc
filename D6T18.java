import java.sql.*;
import java.util.Scanner;

public class D6T18{
    public static void main(String[]args){
        String url="jdbc:mysql://localhost:3306/college_management";
        String user="root";
        String password="bharath66143";
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String createTable="CREATE TABLE sales("+
                    "sale_id INT PRIMARY KEY,"+
                    "product_name VARCHAR(100),"+
                    "quantity INT,"+
                    "amount DOUBLE,"+
                    "sale_date DATE)";
            PreparedStatement ps=con.prepareStatement(createTable);
            ps.executeUpdate();
            String insert="INSERT INTO sales VALUES"+
                    "(1,'Laptop',2,50000,'2026-11-01'),"+
                    "(2,'Mobile',3,20000,'2026-11-01'),"+
                    "(3,'Keyboard',5,1500,'2026-11-02'),"+
                    "(4,'Mouse',4,800,'2026-11-02'),"+
                    "(5,'Monitor',2,12000,'2026-11-03'),"+
                    "(6,'Printer',1,7000,'2026-11-03'),"+
                    "(7,'Tablet',2,18000,'2026-11-04'),"+
                    "(8,'Speaker',3,3500,'2026-11-04'),"+
                    "(9,'Smart Watch',4,5000,'2026-11-05'),"+
                    "(10,'Headphones',5,2000,'2026-11-05'),"+
                    "(11,'Laptop',1,55000,'2026-11-06'),"+
                    "(12,'Mobile',2,25000,'2026-11-06'),"+
                    "(13,'Keyboard',3,1800,'2026-11-07'),"+
                    "(14,'Monitor',1,15000,'2026-11-07'),"+
                    "(15,'Printer',2,8000,'2026-11-08')";
            PreparedStatement ps1=con.prepareStatement(insert);
            ps1.executeUpdate();
            String display="SELECT * FROM sales";
            PreparedStatement ps2=con.prepareStatement(display);
            ResultSet rs=ps2.executeQuery();
            System.out.println("All Sales Records:");
            if(rs.next()){
                System.out.println(rs.getInt("sale_id")+" "+
                        rs.getString("product_name")+" "+
                        rs.getInt("quantity")+" "+
                        rs.getDouble("amount")+" "+
                        rs.getDate("sale_date"));
            }
            String total="SELECT SUM(amount) AS total_revenue FROM sales";
            PreparedStatement ps3=con.prepareStatement(total);
            ResultSet rs1=ps3.executeQuery();
            if(rs1.next()){
                System.out.println("Total Revenue:"+rs1.getDouble("total_revenue"));
            }
            String average="SELECT AVG(amount) AS average_sales FROM sales";
            PreparedStatement ps4=con.prepareStatement(average);
            ResultSet rs2=ps4.executeQuery();
            if(rs2.next()){
                System.out.println("Average Sales:"+rs2.getDouble("average_sales"));
            }
            String maximum="SELECT MAX(amount) AS highest_sales FROM sales";
            PreparedStatement ps5=con.prepareStatement(maximum);
            ResultSet rs3=ps5.executeQuery();
            if(rs3.next()){
                System.out.println("Highest Sales:"+rs3.getDouble("highest_sales"));
            }
            String minimum="SELECT MIN(amount) AS lowest_sales FROM sales";
            PreparedStatement ps6=con.prepareStatement(minimum);
            ResultSet rs4=ps6.executeQuery();
            if(rs4.next()){
                System.out.println("Lowest Sales:"+rs4.getDouble("lowest_sales"));
            }
            String count="SELECT COUNT(*) AS total_transactions FROM sales";
            PreparedStatement ps7=con.prepareStatement(count);
            ResultSet rs5=ps7.executeQuery();
            if(rs5.next()){
                System.out.println("Total Transactions:"+rs5.getInt("total_transactions"));
            }
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter Sale Date(YYYY-MM-DD):");
            String date=sc.next();
            String search="SELECT * FROM sales WHERE sale_date=?";
            PreparedStatement ps8=con.prepareStatement(search);
            ps8.setDate(1,Date.valueOf(date));
            ResultSet rs6=ps8.executeQuery();
            System.out.println("Sales on "+date+":");
            if(rs6.next()){
                System.out.println(rs6.getInt("sale_id")+" "+
                        rs6.getString("product_name")+" "+
                        rs6.getInt("quantity")+" "+
                        rs6.getDouble("amount")+" "+
                        rs6.getDate("sale_date"));
            }else{
                System.out.println("No Sales Found");
            }
            con.close();
            sc.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
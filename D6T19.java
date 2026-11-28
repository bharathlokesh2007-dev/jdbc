
import java.sql.*;
public class D6T19{
    public static void main(String[]args){
        String url="jdbc:mysql://localhost:3306/college_management";
        String user="root";
        String password="bharath66143";
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String createCustomers="CREATE TABLE customers2("+
                    "customer_id INT PRIMARY KEY,"+
                    "customer_name VARCHAR(100),"+
                    "email VARCHAR(100))";
            PreparedStatement ps=con.prepareStatement(createCustomers);
            ps.executeUpdate();
            String createProducts="CREATE TABLE products1("+
                    "product_id INT PRIMARY KEY,"+
                    "product_name VARCHAR(100),"+
                    "price DOUBLE)";
            PreparedStatement ps1=con.prepareStatement(createProducts);
            ps1.executeUpdate();
            String createSales="CREATE TABLE sales1("+
                    "order_id INT PRIMARY KEY,"+
                    "customer_id INT,"+
                    "product_id INT,"+
                    "quantity INT,"+
                    "total_amount DOUBLE)";
            PreparedStatement ps2=con.prepareStatement(createSales);
            ps2.executeUpdate();
            String insertCustomers="INSERT INTO customers2 VALUES"+
                    "(1,'Ravi','ravi@gmail.com'),"+
                    "(2,'Suresh','suresh@gmail.com'),"+
                    "(3,'Kiran','kiran@gmail.com'),"+
                    "(4,'Priya','priya@gmail.com'),"+
                    "(5,'Arun','arun@gmail.com')";
            PreparedStatement ps3=con.prepareStatement(insertCustomers);
            ps3.executeUpdate();
            String insertProducts="INSERT INTO products1 VALUES"+
                    "(101,'Laptop',50000),"+
                    "(102,'Mobile',25000),"+
                    "(103,'Keyboard',1500),"+
                    "(104,'Mouse',800),"+
                    "(105,'Monitor',12000)";
            PreparedStatement ps4=con.prepareStatement(insertProducts);
            ps4.executeUpdate();
            String insertSales="INSERT INTO sales1 VALUES"+
                    "(1,1,101,1,50000),"+
                    "(2,1,103,2,3000),"+
                    "(3,2,102,1,25000),"+
                    "(4,3,104,3,2400),"+
                    "(5,4,105,1,12000),"+
                    "(6,2,103,1,1500)";
            PreparedStatement ps5=con.prepareStatement(insertSales);
            ps5.executeUpdate();
            String purchaseReport="SELECT c.customer_name,p.product_name,"+
                    "s.quantity,s.total_amount "+
                    "FROM customers2 c "+
                    "INNER JOIN sales1 s ON c.customer_id=s.customer_id "+
                    "INNER JOIN products1 p ON s.product_id=p.product_id";
            PreparedStatement ps6=con.prepareStatement(purchaseReport);
            ResultSet rs=ps6.executeQuery();
            System.out.println("Customer Purchase Report:");
            if(rs.next()){
                System.out.println(rs.getString("customer_name")+" "+
                        rs.getString("product_name")+" "+
                        rs.getInt("quantity")+" "+
                        rs.getDouble("total_amount"));
            }
            String allCustomers="SELECT c.customer_name,s.order_id "+
                    "FROM customers2 c LEFT JOIN sales1 s "+
                    "ON c.customer_id=s.customer_id";
            PreparedStatement ps7=con.prepareStatement(allCustomers);
            ResultSet rs1=ps7.executeQuery();
            System.out.println("All Customers:");
            if(rs1.next()){
                System.out.println(rs1.getString("customer_name")+" "+
                        rs1.getObject("order_id"));
            }
            String orderCount="SELECT c.customer_name,"+
                    "COUNT(s.order_id) AS total_orders "+
                    "FROM customers2 c LEFT JOIN sales1 s "+
                    "ON c.customer_id=s.customer_id "+
                    "GROUP BY c.customer_id,c.customer_name";
            PreparedStatement ps8=con.prepareStatement(orderCount);
            ResultSet rs2=ps8.executeQuery();
            System.out.println("Customer Order Count:");
            if(rs2.next()){
                System.out.println(rs2.getString("customer_name")+" "+
                        rs2.getInt("total_orders"));
            }
            con.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}

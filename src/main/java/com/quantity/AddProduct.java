package com.quantity;

import java.sql.*;

public class AddProduct {

    static final String url = "jdbc:mysql://localhost:3306/review7jdbc";
    static final String user = "root";
    static final String pass = "Diya@1234";

    public static void main(String[] args) {
      String insertQuery = "INSERT INTO Product(product_name,category,price,stock) VALUES(?,?,?,?)";
//        String selectQuery = "SELECT * FROM Products";


//        place order
//      insert into Orders(customer_id,order_date,total_amount,status) values(?,?,?,'Placed')";

//        String deleteOrder="DELETE FROM Orders WHERE order_id=?";
//

//        display customer order
//        select * from Orders where customer_id=?
//

//        select * from Product where stock>0

//        INSERT INTO Order_Item(order_id,product_id,quantity,price) VALUES(?,?,?,?)"




        try (Connection con = DriverManager.getConnection(url, user, pass)){
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setString(1,"Books" );
            ps.setString(2,"Stationary" );
            ps.setDouble(3,4000.98 );
            ps.setInt(4, 26);
             int rs = ps.executeUpdate();


        }
        catch (SQLException e) {
            e.getMessage();
        }

    }
}
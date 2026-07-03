package com.quantity;

import java.sql.*;

public class AddCustomer {

    static final String url = "jdbc:mysql://localhost:3306/review7jdbc";
    static final String user = "root";
    static final String pass = "Diya@1234";

    public static void main(String[] args) {
//        String insertQuery = "INSERT INTO Customer(customer_name, email, city) VALUES(?, ?, ?)";
        String selectQuery = "SELECT * FROM Customer";


        try (Connection con = DriverManager.getConnection(url, user, pass)){
            PreparedStatement ps = con.prepareStatement(selectQuery);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt("customer_id") );
                    System.out.println( rs.getString("customer_name"));
                    System.out.println(rs.getString("email"));
                    System.out.println(rs.getString("city"));


                }


        }
        catch (SQLException e) {
            e.getMessage();
        }

    }
}




//            ps.setString(1, "Diya");
//            ps.setString(2, "diya@gmail.com");
//            ps.setString(3, "Rajpura");
//            ps.executeUpdate();
//            System.out.println("Customer Registered Successfully.\n");
//
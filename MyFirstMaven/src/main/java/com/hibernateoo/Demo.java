package com.hibernateoo;

import java.sql.*;

public class Demo {

    public static void main(String[] args) throws Exception {

        // SQL query to insert data
        String s = "INSERT INTO userinfo VALUES (102, 'shalini', 32, 'pune')";

        // Load MySQL Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish database connection
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/db",
                "root",
                "rachna498"
        );

        // Create statement
        Statement stmt = con.createStatement();

        // Execute query
        int i = stmt.executeUpdate(s);

        // Display result
        System.out.println(i);

        // Close connection
        con.close();

        System.out.println("Done.");
    }
}
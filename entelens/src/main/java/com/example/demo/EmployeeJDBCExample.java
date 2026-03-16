package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * @author ENTELENS
 * JDBC Call
 */
public class EmployeeJDBCExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/spring_demo";
        String username = "root";
        String password = "Root!@#$%^&*123";

        try {

            // 1 Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2 Create Connection
            Connection con = DriverManager.getConnection(url, username, password);

            // 3 Create Statement
            Statement stmt = con.createStatement();

            // 4 Execute Query
            String sql = "SELECT * FROM employee";
            ResultSet rs = stmt.executeQuery(sql);

            // 5 Process Result
            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String dept = rs.getString("department");

                System.out.println(id + " | " + name + " | " + dept);
            }

            // 6 Close Connection
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
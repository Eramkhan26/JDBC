package com.shine;


//import static java.lang.Class.forName;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {

        String url="jdbc:mysql://localhost:3306/training_db";
        String user="root";
        String password="Er@m7863";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection(url,user,password);
            DatabaseMetaData meta=con.getMetaData();
            System.out.println("ProductName :"+meta.getDatabaseProductName());
            System.out.println("Product Version :"+meta.getDatabaseProductVersion());
            System.out.println("Product Driver :"+meta.getDriverName());
            System.out.println(meta.getDatabaseProductName());
            con.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }


    }
}

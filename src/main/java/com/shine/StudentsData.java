package com.shine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentsData {

    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/training_db";
        String username="root";
        String password="Er@m7863";

        String sql="insert into students(name,exam_id) values (?,?)";

        try{
            Connection con= DriverManager.getConnection(url,username,password);
            PreparedStatement ps=con.prepareStatement(sql);
            con.setAutoCommit(false);
            System.out.println("Enter the number of Students you want to insert");
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            for(int i=1;i<=n;i++)
            {
                System.out.println("Enter Student Name");
                String name=sc.next();
                ps.setString(1,name);
                System.out.println("Enter Student Exam ID");
                int exam_id=sc.nextInt();
                ps.setInt(2,exam_id);
                ps.addBatch();

            }
            ps.executeBatch();
            con.commit();

            System.out.println("Data commited ");


        }catch(SQLException e){
           e.printStackTrace();
        }
    }
}

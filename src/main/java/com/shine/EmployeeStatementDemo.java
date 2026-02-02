package com.shine;

import java.sql.*;

import static java.lang.Class.forName;

public class EmployeeStatementDemo {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/training_db";
        String user="root";
        String password="Er@m7863";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection(url,user,password);
            Statement stmt=con.createStatement();

            String sql="Create table if not exists employees (" +
                    "emp_id int primary key auto_increment ," +
                    "name varchar(100) not null ," +
                    "salary double not null )";
            stmt.executeUpdate(sql);
            stmt.executeUpdate("insert into employees(name,salary) values('Eram',10000000),('muda',10000000),('Sana',100000000),('ratna',50000)");
            ResultSet rs=stmt.executeQuery("select * from employees");
            while(rs.next()){

                int id=rs.getInt("emp_id");
                double salary=rs.getDouble("salary");
                String name=rs.getString("name");
//                System.out.println(id);
//                System.out.println(rs.getString("name"));
//                System.out.println(salary);
                System.out.printf("%d | %s | %.2f\n",id,name,salary);
            }

            ResultSet rs1=stmt.executeQuery("select * from employees where emp_id<4");
            while(rs1.next()){
                int id=rs1.getInt("emp_id");
                double salary=rs1.getDouble("salary");
                String name=rs1.getString("name");
//                System.out.println(id);
//                System.out.println(salary);
//                System.out.println(name);
                System.out.printf("%d | %s | %.2f\n",id,name,salary);
            }
            con.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

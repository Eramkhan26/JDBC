package com.shine;

import java.sql.*;

public class ResultSetMetadataDemo {
     public static void main(String[] args)  {
         String url="jdbc:mysql://localhost:3306/training_db";
         String user="root";
         String password="Er@m7863";
         String sql="Select * from employees where salary>60000";
         try{
             Connection con = DriverManager.getConnection(url,user,password);
             PreparedStatement ps=con.prepareStatement(sql);

             ResultSet rs=ps.executeQuery();

             ResultSetMetaData meta=rs.getMetaData();
             int column=meta.getColumnCount();
             for(int i=1;i<=column;i++){
                 System.out.println(meta.getColumnName(i) + meta.getColumnTypeName(i));
             }

             while (rs.next()){
                 for(int i=1;i<=column;i++){
                     System.out.println(rs.getObject(i)+",");
                 }
             }

//             while(rs.next()){
//                 String name=rs.getString("name");
//                 double salary=rs.getDouble("salary");
//                 int id=rs.getInt("emp_id");
//                 System.out.printf("%d | %s | %.2f\n", id, name, salary);
//             }
         } catch (SQLException e) {
             throw new RuntimeException(e);
         }

     }
}

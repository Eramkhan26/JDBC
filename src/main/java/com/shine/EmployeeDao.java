package com.shine;

import java.sql.*;

public class EmployeeDao {
    String url="jdbc:mysql://localhost:3306/training_db";
    String user="root";
    String password="Er@m7863";


    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,user,password);
    };

    public void addEmployee(String name,double salary) throws SQLException{
        String sql="insert into employees(name,salary) values(?,?)";
        try {
            Connection con=getConnection();
            PreparedStatement  ps=con.prepareStatement(sql);

            ps.setString(1,name);
            ps.setDouble(2,salary);

            ps.executeUpdate();
            System.out.println("Employee added successfully"+ name);

            con.close();
        }
        catch(SQLException e){
            System.out.println(e);
        }
    }

    public void updateSallary(int id, double newSalary) throws SQLException{
        String sql="Update employees set salary=? where emp_id=?";
        try{
            Connection con=getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setDouble(1, newSalary);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Employee updated successfully"+ id);

            con.close();

        }
        catch(SQLException e){
            System.out.println(e);
        }
    }


    public  void deleteEmployee(int id) throws SQLException{
        String sql="delete from employees where emp_id=?";
        try {
            Connection con=getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Employee deleted successfully"+ id);
            con.close();
        }
        catch(SQLException e){
            System.out.println(e);
        }
    }

    public  void listEmployees() throws SQLException{
        String sql="select * from employees";
        try {
            Connection con=getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                String name=rs.getString("name");
                double salary=rs.getDouble("salary");
                int id=rs.getInt("emp_id");
                System.out.printf("%d | %s | %.2f\n", id, name, salary);
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }

    public  void findById(int id) throws SQLException{
        String sql="select * from employees where emp_id=?";
        try {
            Connection con=getConnection();
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs=ps.executeQuery();
            while (rs.next()) {
                String name=rs.getString("name");
                double salary=rs.getDouble("salary");
                int ids=rs.getInt("emp_id");
                System.out.printf("%d | %s | %.2f\n", ids, name, salary);
            }
            con.close();
        }
        catch(SQLException e){
            System.out.println(e);
        }
    }
}

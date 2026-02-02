package JDBC_prac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeDao {
    private final String url="jdbc:mysql://localhost:3306/training_db";
    private final String user="root";
    private final String password="Er@m7863";

    public Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,user,password);
    }

    public  void addEmployee(String name, Double salary){
        String querry="Inset into empolyee(name,salary) values(?,?)";
        try{
            Connection con=getConnection();
            PreparedStatement pstmt=con.prepareStatement(querry);
            pstmt.setString(1,"Eram");
            pstmt.setDouble(2,50000);
            pstmt.executeUpdate();
        }
        catch (SQLException sq){
            System.out.println(sq);
        }
    }

    public void updateEmployee(int id,double salary){
        String querry="Update employee set salary=? where id=?";

        try{
            Connection con = getConnection();
            PreparedStatement ptsmt= con.prepareStatement(querry);
            ptsmt.setDouble(1,id);
            ptsmt.setDouble(2,salary);
            ptsmt.executeUpdate();
        }catch (SQLException e){
            System.out.println("Hello");
        }
    }

    public  void  deleteEmployee(int id){
        String querry="Delete employee where id=?";
        try{
            Connection con=getConnection();
            PreparedStatement ptsmt=con.prepareStatement(querry);
            ptsmt.setInt(1,id);;
            ptsmt.executeUpdate();
        }
        catch (SQLException e){
            System.out.println(e);
        }
    }

    public  void  searchEmployee(int id){
        String ele="Select name,salary where id=?";
        try {
            Connection con= getConnection();
            PreparedStatement pre=con.prepareStatement(ele);
            pre.setInt(1,id);
            pre.executeUpdate();
        }catch (SQLException e){
            System.out.println(e);
        }
    }




}

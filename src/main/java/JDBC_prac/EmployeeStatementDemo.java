package JDBC_prac;
import java.sql.*;

public class EmployeeStatementDemo {
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/training_db";
        String user="root";
        String password="Er@m7863";

        try{
            Connection con = DriverManager.getConnection(url,user,password);
            Statement stm= (Statement) con.createStatement();
            String createState="create table if not exist employee ("+
                    "emp_id primary key auto_increment" +
                    "name varChar(50) Not Null" + "salary double not null" + ")";
            stm.execute(createState);

            //Insert
            String val="Insert into employee(name,salary) values ('Khan',50000),('Eram',50000)";
            stm.executeUpdate(val);

            //Display
            String outputQuerry="Select name,salary from employee";
            ResultSet res=stm.executeQuery(outputQuerry);
            while (res.next()){
                String name=res.getString("name");
                int Salary=res.getInt("Salary");
                System.out.println("%s , %d"+name + " " + Salary);

            }

            //uPDATE

            String updateQuerry="Update employee set sallary=50000 where name='Eram'";
            stm.executeUpdate(updateQuerry);


            String deleteQuerry="Delete from employee where name='abs'";
            stm.executeUpdate(deleteQuerry);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}

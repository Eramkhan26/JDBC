import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC {
    private static final String JDBC_URL =
            "jdbc:mysql://localhost:3306/EmployeeStatementDemo";
    private static final String USER = "root";
    private static final String PASSWORD = "Er@m7863";

    private static final String SQL_SELECT_ALL =
            "SELECT id, name FROM employees";

    public static void main(String[] args) {

        String createTableSQL="CREATE TABLE IF NOT EXISTS  employee(" +
                "emp_id INT PRIMARY KEY AUTO_INCREMENT," +
                "name Varchar(100) Not Null, " +
                "salary DOUBLE NOT NULL" +
                ")";
        try (Connection connection =
                     DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SQL_SELECT_ALL)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                System.out.println("ID=" + id + ", Name=" + name);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

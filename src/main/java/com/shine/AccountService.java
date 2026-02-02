package com.shine;


import java.sql.*;


public class AccountService {

    String url = "jdbc:mysql://localhost:3306/training_db";
    String user = "root";
    String password = "Er@m7863";


    String createTableSql = "CREATE TABLE IF NOT EXISTS accounts (" +
            "acc_id int primary key," +
            "name varchar(100) not null, " +
            "balance Double not null" + ")";
    String insertAcc1 =
            "INSERT INTO accounts (acc_id, name, balance) VALUES (1, 'Account A', 10000) " +
                    "ON DUPLICATE KEY UPDATE name='Account A', balance=10000";

    String insertAcc2 =
            "INSERT INTO accounts (acc_id, name, balance) VALUES (2, 'Account B', 5000) " +
                    "ON DUPLICATE KEY UPDATE name='Account B', balance=5000";


    public void setupDatabase() throws SQLException {
        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate(createTableSql);
            stmt.executeUpdate(insertAcc1);
            stmt.executeUpdate(insertAcc2);

            System.out.println("Table created and accounts inserted.");
        }
    }

    public void transfer(int fromAccId, int toAccId, int amount) throws SQLException {
        String withdrawSql = "Update accounts set balance=balance-? where acc_id=?";
        String depositSql = "Update accounts set balance=balance+? where acc_id=?";

        Connection con = null;
        PreparedStatement withdrawStmt = null;
        PreparedStatement depositStmt = null;

        try {
            con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(false);

            withdrawStmt = con.prepareStatement(withdrawSql);
            withdrawStmt.setDouble(1, amount);
            withdrawStmt.setInt(2, fromAccId);

            int row1 = withdrawStmt.executeUpdate();
            if (row1 == 0) {
                throw new SQLException("Withdraw failed");
            }

            //Deposit

            depositStmt = con.prepareStatement(depositSql);
            depositStmt.setDouble(1, amount);
            depositStmt.setInt(2, toAccId);
            int row2 = depositStmt.executeUpdate();

            if (row2 == 0) {
                throw new SQLException("Deposit failed");
            }
            con.commit();
            System.out.println("\nTransfer Successful!");
        } catch (Exception e) {
            System.out.println("Transfer Failed!");
            if (con != null) {
                con.rollback();
            }
            throw e;
        } finally {
            if (withdrawStmt != null) {
                withdrawStmt.close();
            }
            if (depositStmt != null) {
                depositStmt.close();
            }
            if (con != null) {
                con.close();
            }
        }
    }

    public void printBalances() throws SQLException {
        String sql = "SELECT acc_id, name, balance FROM accounts";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("Account balances:");
            while (rs.next()) {
                System.out.printf("%d - %s: %.2f%n",
                        rs.getInt("acc_id"),
                        rs.getString("name"),
                        rs.getDouble("balance"));
            }
        }
    }
}

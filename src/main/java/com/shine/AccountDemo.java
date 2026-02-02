package com.shine;

import java.sql.SQLException;

import java.sql.SQLException;

public class AccountDemo {

    public static void main(String[] args) {
        AccountService service = new AccountService();

        try {
            service.setupDatabase();
            service.printBalances();
            service.transfer(1, 2, 2000);
            service.printBalances();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

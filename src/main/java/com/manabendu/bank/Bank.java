package com.manabendu.bank;
import com.manabendu.bank.credentials.DataBaseCredentials;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Bank {

    public Connection conn;

    Bank(){
        try {
            String url = DataBaseCredentials.getUrl();
            String admin = DataBaseCredentials.getAdmin();
            String password = DataBaseCredentials.getPassword();
            this.conn = DriverManager.getConnection(url, admin, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

package com.manabendu.bank;

import java.sql.SQLException;

public interface Operations {

    double getBalance();

    void debit(double amount) throws SQLException;


    void credit(double amount) throws SQLException;


    void transfer(long receiver, double amount) throws Exception;

    void getTransactions() throws Exception;
}

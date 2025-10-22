package com.manabendu.bank;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;

public class OpenAccount extends Bank{

    private final String master;
    private int pin;
    private long acc_no;
    private double balance;


    public OpenAccount(String master, int pin, double balance){
        super();
        this.master = master;
        this.pin = pin;
        this.balance = balance;
        this.setAccNo();
    }

    public void setAccNo(){
        Random rnd = new Random(); //1129357495
        acc_no = rnd.nextLong(1129000005,1129999995);
        acc_no *= 10;
        acc_no += rnd.nextInt(1, 9);
        acc_no /= 10;
    }
    public long getAccNo(){
        return acc_no;
    }
    public boolean createAccount() throws SQLException {
        String openQuery = "Insert Into accounts (acc_no, master, ifsc_code, balance, pin) values (?,?,?,?,?)";
        int rowsEffected = 0;
        try {
            PreparedStatement pr = conn.prepareStatement(openQuery);
            pr.setLong(1, acc_no);
            pr.setString(2,master);
            pr.setString(3, "SBI000458IN");
            pr.setDouble(4, balance);
            pr.setInt(5, pin);
            rowsEffected = pr.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            conn.close();
        }
        return rowsEffected > 0;
    }
}

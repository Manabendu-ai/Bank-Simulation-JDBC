package com.manabendu.bank;

import java.sql.*;

public class LoginAccount extends Bank implements Operations{

    private final long acc_no;
    private int pin;
    private String query;
    private String transactionQuery;
    private PreparedStatement pr;
    private PreparedStatement tpr;
    private boolean recFlag;

    public LoginAccount(long acc_no, int pin) {
        this.acc_no = acc_no;
        this.pin = pin;
        this.recFlag = false;
        Authenticate ac = new  Authenticate();
        try {
            boolean hasAccount = ac.authenticate(acc_no, pin);
        } catch (Exception e) {
            throw new InvalidAccountException();
        }
    }

    public String getMasterName(){
        query = "SELECT master FROM accounts WHERE acc_no = ? and pin = ?";
        String master = "";
        try {
            pr = conn.prepareStatement(query);
            pr.setLong(1, acc_no);
            pr.setLong(2, pin);
            ResultSet res = pr.executeQuery();
            if(res.next()){
                master = res.getString("master");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return master;
    }

    @Override
    public double getBalance() {
        query = "SELECT balance FROM accounts WHERE acc_no = ? and pin = ?";
        double balance = 0.0;
        try {
            pr = conn.prepareStatement(query);
            pr.setLong(1, acc_no);
            pr.setLong(2, pin);
            ResultSet res = pr.executeQuery();
            if(res.next()){
                balance = res.getDouble("balance");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return balance;
    }

    public boolean isLiable(double amount){
        return getBalance() >= amount;
    }

    public int operate1(long acc_no, String qr, String tqr, double amount) throws SQLException {
        conn.setAutoCommit(false);
        pr = conn.prepareStatement(qr);
        pr.setDouble(1, amount);
        pr.setLong(2, acc_no);

        tpr = conn.prepareStatement(tqr);
        tpr.setLong(1, acc_no);
        tpr.setDouble(2, amount);

        return pr.executeUpdate() + tpr.executeUpdate();
    }

    public int operate1(long acc_no, String qr, String tqr,long rec, double amount) throws SQLException {
        conn.setAutoCommit(false);
        pr = conn.prepareStatement(qr);
        pr.setDouble(1, amount);
        pr.setLong(2, acc_no);

        tpr = conn.prepareStatement(tqr);
        tpr.setLong(1, acc_no);
        tpr.setDouble(2, amount);
        tpr.setLong(3, rec);
        return pr.executeUpdate() + tpr.executeUpdate();
    }

    @Override
    public void debit(double amount) throws SQLException {
        if(isLiable(amount)){
            query = "Update accounts Set balance = balance - ? where acc_no = ?";
            transactionQuery = "insert into transaction (acc_id, debit) values (?,?)";
            try {
                int ra = operate1(acc_no,query,transactionQuery, amount);
                if(ra > 0){
                    System.out.println("Amount : "+amount+" Debited From :  "+acc_no);
                } else {
                    System.out.println("Debit Interrupted");
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                System.out.println(e.getMessage());
            } finally {
                conn.setAutoCommit(true);
            }
        } else {
            throw new InsufficientBalanceException(getBalance());
        }
    }

    public void debit(double amount, long receiver) throws SQLException {
        if(isLiable(amount)){
            query = "Update accounts Set balance = balance - ? where acc_no = ?";
            transactionQuery = "insert into transaction (acc_id, debit, transfer_id) values (?,?,?)";
            try {
                int ra = operate1(acc_no,query,transactionQuery,receiver, amount);
                if(ra > 0){
                    System.out.println("Amount : "+amount+" Debited From :  "+acc_no);
                } else {
                    System.out.println("Debit Interrupted");
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                System.out.println(e.getMessage());
            } finally {
                conn.setAutoCommit(true);
            }
        } else {
            throw new InsufficientBalanceException(getBalance());
        }
    }

    @Override
    public void credit(double amount) throws SQLException {
        query = "Update accounts Set balance = balance + ? where acc_no = ?";
        transactionQuery = "insert into transaction (acc_id, credit) values (?,?)";
        try {
            int ra = operate1(acc_no, query, transactionQuery, amount);
            if(ra > 0){
                System.out.println("Amount : "+amount+" Credited To :  "+acc_no);
            } else {
                System.out.println("Credit Interrupted");
            }conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            System.out.println(e.getMessage());
        } finally {
            conn.setAutoCommit(true);
        }
    }

    @Override
    public void transfer(long receiver, double amount) throws Exception {
        Authenticate acRec = new Authenticate();
        try {
            boolean hasAccount = acRec.authenticate(receiver);
            try {
                debit(amount, receiver);
            }catch (Exception e){
                System.out.println("Insufficient Balance: "+getBalance());
                return;
            }
            query = "Update accounts Set balance = balance + ? where acc_no = ?";
            PreparedStatement crRec = conn.prepareStatement(query);
            crRec.setDouble(1, amount);
            crRec.setLong(2, receiver);
            int scs = crRec.executeUpdate();
            if(scs > 0){
                System.out.println("Transfer Success!");
            }
        } catch (Exception e) {
            throw new InvalidReceiverException();
        }
    }

    @Override
    public void getTransactions() throws SQLException {
        double db, cr;
        Timestamp ts;
        long tr_id;
        query = "select debit, credit, txn_time, transfer_id from transaction where acc_id = ?";
        tpr = conn.prepareStatement(query);
        tpr.setLong(1,acc_no);
        ResultSet res = tpr.executeQuery();
        System.out.println("==============Transactions of acc id : "+acc_no+"==============");
        System.out.printf("%-12s | %-12s | %-20s | %-15s%n", "Debit", "Credit", "Time", "Transfer_id");
        System.out.println("---------------------------------------------------------------------");
        while(res.next()){
            db = res.getDouble("debit");
            cr = res.getDouble("credit");
            ts = res.getTimestamp("txn_time");
            tr_id = res.getLong("transfer_id");
            System.out.printf("%-12.2f | %-12.2f | %-20s | %-15d%n", db, cr, ts.toString(), tr_id);
        }
        System.out.println(" You Have Reached The End!");
        res.close();
        tpr.close();
    }

}

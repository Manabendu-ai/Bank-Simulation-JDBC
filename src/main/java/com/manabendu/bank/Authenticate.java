package com.manabendu.bank;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Authenticate extends Bank{
    public boolean authenticate(long acc_no) throws InvalidAccountException{
        String query = "Select acc_no from accounts where acc_no = ?";
        boolean hasNext=false;
        try {
            PreparedStatement pr = conn.prepareStatement(query);
            pr.setLong(1, acc_no);
            ResultSet res = pr.executeQuery();
            hasNext = res.next();
            if(!hasNext){
                throw new InvalidAccountException();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
        return hasNext;
    }
    public boolean authenticate(long acc_no, int pin) throws InvalidAccountException{
        String query = "Select acc_no, pin from accounts where acc_no = ? and pin = ?";
        boolean hasNext=false;
        try {
            PreparedStatement pr = conn.prepareStatement(query);
            pr.setLong(1, acc_no);
            pr.setInt(2, pin);
            ResultSet res = pr.executeQuery();
            hasNext = res.next();
            if(!hasNext){
                throw new InvalidAccountException();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
        return hasNext;
    }
}

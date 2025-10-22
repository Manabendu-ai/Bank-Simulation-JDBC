package com.manabendu.bank;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Simulation {
    LoginAccount acc1;
    Scanner sc = new Scanner(System.in);
    String master = "";

    private void menu1(){
        System.out.println("==========WELCOME TO MK BANK==========");
        System.out.println("SELECT OPERATION: ");
        System.out.println("1) LOGIN TO EXISTING ACCOUNT");
        System.out.println("2) OPEN A NEW ACCOUNT");
    }
    private void menu2(){
        System.out.println("SELECT OPERATION: ");
        System.out.println("1) CHECK BALANCE: ");
        System.out.println("2) WITHDRAW AMOUNT: ");
        System.out.println("3) DEPOSIT AMOUNT: ");
        System.out.println("4) TRANSFER AMOUNT: ");
        System.out.println("5) TRANSACTION HISTORY: ");
        System.out.println("6) EXIT: ");
    }
    private void getBalance(){
        System.out.println("CURRENT BALANCE: "+acc1.getBalance());
    }
    private void withdraw(){
        System.out.println("ENTER AMOUNT TO WITHDRAW: ");
        double amount = sc.nextDouble();
        try{
            acc1.debit(amount);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void deposit(){
        System.out.println("ENTER AMOUNT TO DEPOSIT: ");
        double amount = sc.nextDouble();
        try{
            acc1.credit(amount);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void transfer(){
        System.out.println("ENTER RECEIVER ACCOUNT NUMBER: ");
        long rec = sc.nextLong();
        System.out.println("ENTER AMOUNT TO TRANSFER: ");
        double amount = sc.nextDouble();
        try{
            acc1.transfer(rec,amount);
        } catch (Exception e){
            System.out.println("Transfer Failed: "+e.getMessage());
        }
    }

    public void transactions(){
        try{
            acc1.getTransactions();
        }catch (Exception e){
            System.out.println("BANK SERVER DOWN, PLEASE TRY AGAIN LATER!");
        }
    }
    private void loginOperation(){
        System.out.println("ENTER YOUR ACCOUNT NUMBER : ");
        long acc_id = sc.nextLong();
        System.out.println("ENTER YOUR 4-DIGIT PIN : ");
        int pin = sc.nextInt();
        try {
             acc1 = new LoginAccount(acc_id, pin);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return;
        }
        master = acc1.getMasterName();
        System.out.println("WELCOME "+master.toUpperCase());
        while (true){
            menu2();
            int op1 = sc.nextInt();
            switch (op1){
                case 1 :
                    getBalance();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    transactions();
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
                    System.out.println("CHOOSE A VALID OPERATION!");
            }
            System.out.println("DO YOU WANT TO CONTINUE[Y/N]? ");
            String choice = sc.next().toLowerCase();
            if(choice.equals("n")){
                System.out.println("THANKS FOR VISITING MK BANK!");
                System.exit(0);
            }
        }

    }
    private void openOperation(){
        String name;
        int pin;
        double balance=0.0;
        System.out.println("ENTER YOUR FULL NAME: ");
        name = sc.next();
        System.out.println("SET A 4-DIG PIN: ");
        pin = sc.nextInt();
        System.out.println("DEPOSIT AN INITIAL AMOUNT (MIN 500): ");
        while (balance < 500){
            balance = sc.nextDouble();
            if(balance < 500){
                System.out.println("PLEASE DEPOSIT AN AMOUNT OF MIN 500!");
            }
        }
        OpenAccount acc = new OpenAccount(name,pin,balance);
        try {
            boolean success = acc.createAccount();
            if(success){
                System.out.println("ACCOUNT CREATED SUCCESSFULLY\nACCOUNT NO: "+acc.getAccNo());
                return;
            }
            System.out.println("ACCOUNT CREATION FAILED!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void exe(){
        while (true){
            menu1();
            int op1 = sc.nextInt();
            switch (op1){
                case 1 :
                    loginOperation();
                    break;
                case 2:
                    openOperation();
                    break;
                default:
                    System.out.println("CHOOSE A VALID OPERATION!");
            }
            System.out.println("DO YOU WANT TO CONTINUE[Y/N]? ");
            String choice = sc.next().toLowerCase();
            if(choice.equals("n")){
                System.out.println("THANKS FOR VISITING MK BANK!");
                break;
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        Simulation sim = new Simulation();
        sim.exe();
//        acc1.credit(50000000);
//        try {
//            acc1.debit(95000);
//        } catch (Exception e) {
//            System.out.println("Insufficient Balance");
//        }
//        acc1.transfer(1127398747, 5000);
//        acc1.transfer(1127398747,100000);
//        acc1.transfer(1127398747,6000);
//        LoginAccount acc = new LoginAccount(1129357495, 1001);
//        acc.getTransactions();
    }

}

package com.manabendu.bank;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(double balance) {
        super("Insufficient Balance: "+balance);
    }
}

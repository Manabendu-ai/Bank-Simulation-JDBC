package com.manabendu.bank;

public class InvalidAccountException extends RuntimeException {
    public InvalidAccountException() {
        super("Invalid Account Number or Password");
    }
}

package com.manabendu.bank;

public class InvalidReceiverException extends RuntimeException {
    public InvalidReceiverException() {
        super("Invalid Receiver Account!");
    }
}

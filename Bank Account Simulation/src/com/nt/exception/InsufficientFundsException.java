package com.nt.exception;

/** Custom runtime exception for insufficient funds */
public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

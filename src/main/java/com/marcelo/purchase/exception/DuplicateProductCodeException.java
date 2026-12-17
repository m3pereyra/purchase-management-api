package com.marcelo.purchase.exception;

public class DuplicateProductCodeException extends RuntimeException{

    public DuplicateProductCodeException(String message) {
        super(message);
    }
}

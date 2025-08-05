package com.crudspringbootdemo.exception;

public class TituNotFoundException extends RuntimeException{
    public TituNotFoundException(String message) {
        super(message);
    }
}

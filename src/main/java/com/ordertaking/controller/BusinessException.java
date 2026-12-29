package com.ordertaking.controller;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}

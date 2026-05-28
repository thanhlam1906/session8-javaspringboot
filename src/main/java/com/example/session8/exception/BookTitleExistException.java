package com.example.session8.exception;

public class BookTitleExistException extends RuntimeException {
    public BookTitleExistException(String message) {
        super(message);
    }
}

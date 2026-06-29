package com.example.book_management.Domain.exceptions;

public class BookNotFoundException extends BusinessException {

    public BookNotFoundException(Long id) {
        super("Book with id " + id + " not found.");
    }

}
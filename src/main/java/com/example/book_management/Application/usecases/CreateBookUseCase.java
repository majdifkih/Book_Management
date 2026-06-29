package com.example.book_management.Application.usecases;


import com.example.book_management.Application.dto.request.CreateBookRequest;
import com.example.book_management.Application.dto.response.BookResponse;

public interface CreateBookUseCase {
    BookResponse create(CreateBookRequest request);
}
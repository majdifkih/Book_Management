package com.example.book_management.Application.usecases;


import com.example.book_management.Application.dto.request.UpdateBookRequest;
import com.example.book_management.Application.dto.response.BookResponse;

public interface UpdateBookUseCase {
    BookResponse update(Long id, UpdateBookRequest request);
}

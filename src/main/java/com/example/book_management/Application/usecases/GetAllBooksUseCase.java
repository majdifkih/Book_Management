package com.example.book_management.Application.usecases;



import com.example.book_management.Application.dto.response.BookResponse;

import java.util.List;

public interface GetAllBooksUseCase {
    List<BookResponse> getAll();
}
package com.example.book_management.Application.mapper;

import com.example.book_management.Domain.entities.Book;
import com.example.book_management.Application.dto.request.CreateBookRequest;
import com.example.book_management.Application.dto.request.UpdateBookRequest;
import com.example.book_management.Application.dto.response.BookResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    Book toDomain(CreateBookRequest request);
    BookResponse toResponse(Book book);
}
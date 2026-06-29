package com.example.book_management.Application.services;


import com.example.book_management.Application.dto.request.CreateBookRequest;
import com.example.book_management.Application.dto.request.UpdateBookRequest;
import com.example.book_management.Application.dto.response.BookResponse;
import com.example.book_management.Application.mapper.BookMapper;
import com.example.book_management.Application.usecases.*;
import com.example.book_management.Domain.entities.Book;
import com.example.book_management.Domain.exceptions.BookNotFoundException;
import com.example.book_management.Domain.repositories.BookRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookService implements
        CreateBookUseCase,
        UpdateBookUseCase,
        DeleteBookUseCase,
        GetBookByIdUseCase,
        GetAllBooksUseCase {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository,
                       BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public BookResponse create(CreateBookRequest request) {

        Book book = bookMapper.toDomain(request);
        book.setCreatedAt(LocalDateTime.now());

        Book saved = bookRepository.save(book);

        return bookMapper.toResponse(saved);
    }

    @Override
    public BookResponse update(Long id, UpdateBookRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());

        return bookMapper.toResponse(bookRepository.save(book));
    }

    @Override
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }

    @Override
    public BookResponse getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        return bookMapper.toResponse(book);
    }

    @Override
    public List<BookResponse> getAll() {
        return bookRepository.findAll()
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }
}
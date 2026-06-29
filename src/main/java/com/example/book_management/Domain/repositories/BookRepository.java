package com.example.book_management.Domain.repositories;

import com.example.book_management.Domain.entities.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    Book save(Book book);

    Optional<Book> findById(Long id);

    List<Book> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);

    boolean existsByIsbn(String isbn);

}

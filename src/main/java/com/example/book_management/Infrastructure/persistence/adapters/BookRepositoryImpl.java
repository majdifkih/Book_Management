package com.example.book_management.Infrastructure.persistence.adapters;


import com.example.book_management.Domain.entities.Book;
import com.example.book_management.Domain.repositories.BookRepository;
import com.example.book_management.Infrastructure.persistence.entities.BookEntity;
import com.example.book_management.Infrastructure.persistence.repositories.SpringDataBookRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final SpringDataBookRepository jpaRepository;

    public BookRepositoryImpl(SpringDataBookRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Book save(Book book) {
        BookEntity entity = toEntity(book);
        BookEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Book> findById(Long id) {
        return jpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public List<Book> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return jpaRepository.existsByIsbn(isbn);
    }

    // ========================
    // MAPPING DOMAIN <-> ENTITY
    // ========================

    private BookEntity toEntity(Book book) {
        BookEntity entity = new BookEntity();
        entity.setId(book.getId());
        entity.setTitle(book.getTitle());
        entity.setAuthor(book.getAuthor());
        entity.setIsbn(book.getIsbn());
        entity.setPrice(book.getPrice());
        entity.setCreatedAt(book.getCreatedAt());
        return entity;
    }

    private Book toDomain(BookEntity entity) {
        return new Book(
                entity.getId(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getIsbn(),
                entity.getPrice(),
                entity.getCreatedAt()
        );
    }
}
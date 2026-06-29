package com.example.book_management.Infrastructure.persistence.repositories;


import com.example.book_management.Infrastructure.persistence.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataBookRepository extends JpaRepository<BookEntity, Long> {

    boolean existsByIsbn(String isbn);

}
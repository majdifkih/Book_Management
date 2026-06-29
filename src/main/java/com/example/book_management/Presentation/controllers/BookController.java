package com.example.book_management.Presentation.controllers;

import com.example.book_management.Application.dto.request.CreateBookRequest;
import com.example.book_management.Application.dto.request.UpdateBookRequest;
import com.example.book_management.Application.dto.response.BookResponse;
import com.example.book_management.Application.usecases.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final CreateBookUseCase createBookUseCase;
    private final UpdateBookUseCase updateBookUseCase;
    private final DeleteBookUseCase deleteBookUseCase;
    private final GetBookByIdUseCase getBookByIdUseCase;
    private final GetAllBooksUseCase getAllBooksUseCase;

    public BookController(CreateBookUseCase createBookUseCase,
                          UpdateBookUseCase updateBookUseCase,
                          DeleteBookUseCase deleteBookUseCase,
                          GetBookByIdUseCase getBookByIdUseCase,
                          GetAllBooksUseCase getAllBooksUseCase) {

        this.createBookUseCase = createBookUseCase;
        this.updateBookUseCase = updateBookUseCase;
        this.deleteBookUseCase = deleteBookUseCase;
        this.getBookByIdUseCase = getBookByIdUseCase;
        this.getAllBooksUseCase = getAllBooksUseCase;
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody CreateBookRequest request) {
        return ResponseEntity.ok(createBookUseCase.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> update(
            @PathVariable Long id,
            @RequestBody UpdateBookRequest request) {

        return ResponseEntity.ok(updateBookUseCase.update(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(getBookByIdUseCase.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAll() {
        return ResponseEntity.ok(getAllBooksUseCase.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteBookUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
package com.sparta.clf.library.controllers;

import com.sparta.clf.library.dtos.BookDTO;
import com.sparta.clf.library.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping
    public List<BookDTO> getAllBooks() {
        return bookService.getAllBooks();
    }


    @GetMapping("/{id}")
    public BookDTO getBookById(@PathVariable Integer id) {
        return bookService.getBookById(id);
    }


    @PostMapping
    public BookDTO createBook(@RequestBody BookDTO bookDTO) {
        return bookService.saveBook(bookDTO);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Integer id) {
        boolean deleted = bookService.deleteBook(id);
        if (deleted) {
            return ResponseEntity.ok("Book with ID " + id + " was successfully deleted.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

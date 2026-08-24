package com.sparta.clf.library.services;

import com.sparta.clf.library.dtos.BookDTO;
import com.sparta.clf.library.entities.Author;
import com.sparta.clf.library.entities.Book;
import com.sparta.clf.library.mappers.BookMapper;
import com.sparta.clf.library.repositories.AuthorRepository;
import com.sparta.clf.library.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    @Autowired
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.bookMapper = bookMapper;
    }

    // 1. Get all books
    public List<BookDTO> getAllBooks() {
        List<Book> rawBooks = bookRepository.findAll();
        List<BookDTO> bookDTOs = new ArrayList<>();

        for (Book book : rawBooks) {
            bookDTOs.add(bookMapper.toDto(book));
        }

        return bookDTOs;
    }

    // 2. Get a single book by ID
    public BookDTO getBookById(Integer id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Book not found with ID: " + id));

        return bookMapper.toDto(book);
    }

    // 3. Save a new book
    public BookDTO saveBook(BookDTO bookDTO) {
        // We look up the author by name first to ensure they exist in the database
        Author author = authorRepository.findByFullName(bookDTO.getAuthorName())
                .orElseThrow(() -> new NoSuchElementException("Author not found: " + bookDTO.getAuthorName()));

        // Convert DTO to entity and link the real author object
        Book book = bookMapper.toEntity(bookDTO);
        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);
        return bookMapper.toDto(savedBook);
    }

    // 4. Delete a book
    public boolean deleteBook(Integer id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

package com.sparta.clf.library.services;

import com.sparta.clf.library.dtos.AuthorDTO;
import com.sparta.clf.library.entities.Author;
import com.sparta.clf.library.mappers.AuthorMapper;
import com.sparta.clf.library.repositories.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;


    @Autowired
    public AuthorService(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }


    public List<AuthorDTO> getAllAuthors() {
        List<Author> rawAuthors = authorRepository.findAll();
        List<AuthorDTO> authorDTOs = new ArrayList<>();

        for (Author author : rawAuthors) {
            authorDTOs.add(authorMapper.toDto(author));
        }

        return authorDTOs;
    }

    public AuthorDTO getAuthorById(Integer id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Author not found with ID: " + id));

        return authorMapper.toDto(author);
    }
}
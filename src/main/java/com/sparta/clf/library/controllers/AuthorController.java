package com.sparta.clf.library.controllers;

import com.sparta.clf.library.dtos.AuthorDTO;
import com.sparta.clf.library.services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }


    @GetMapping
    public List<AuthorDTO> getAllAuthors() {
        return authorService.getAllAuthors();
    }


    @GetMapping("/{id}")
    public AuthorDTO getAuthorById(@PathVariable Integer id) {
        return authorService.getAuthorById(id);
    }
}
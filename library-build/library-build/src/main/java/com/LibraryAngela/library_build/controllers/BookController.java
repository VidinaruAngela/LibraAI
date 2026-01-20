package com.LibraryAngela.library_build.controllers;

import com.LibraryAngela.library_build.entities.Book;
import com.LibraryAngela.library_build.repositories.BookRepository;
import com.LibraryAngela.library_build.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin
public class BookController {
    private final BookRepository bookRepo;

    public BookController(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    @GetMapping
    public List<Book> all() {
        return bookRepo.findAll();
    }

    @GetMapping("/random")
    public List<Book> randomBooks() {
        List<Book> all = bookRepo.findAll();
        Collections.shuffle(all);
        return all.stream().limit(12).toList();
    }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String q) {
        return bookRepo.findByTitleContainingIgnoreCase(q);

    }
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookRepo.save(book);
    }

}

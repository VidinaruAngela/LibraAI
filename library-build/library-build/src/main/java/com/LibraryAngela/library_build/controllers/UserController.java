package com.LibraryAngela.library_build.controllers;

import com.LibraryAngela.library_build.entities.Book;
import com.LibraryAngela.library_build.entities.BorrowRecords;
import com.LibraryAngela.library_build.entities.User;
import com.LibraryAngela.library_build.repositories.BookRepository;
import com.LibraryAngela.library_build.repositories.UserRepository;
import com.LibraryAngela.library_build.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BookRepository bookRepo;

    // --- Login / create user
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return userRepo.findByEmail(user.getEmail())
                .orElseGet(() -> userRepo.save(user));
    }

    // --- Add favorite book
    @PostMapping("/{userId}/favorites/{bookId}")
    public User addFavorite(@PathVariable Long userId, @PathVariable Long bookId) {
        User u = userRepo.findById(userId).orElseThrow();
        Book b = bookRepo.findById(bookId).orElseThrow();
        u.getFavorites().add(b);
        return userRepo.save(u);
    }

    // --- Get favorite books
    @GetMapping("/{id}/favorites")
    public List<Book> favorites(@PathVariable Long id) {
        User u = userRepo.findById(id).orElseThrow();
        return u.getFavorites();
    }

    // --- Get borrowed books (corectat)
    @GetMapping("/{id}/borrowed")
    public List<Book> borrowed(@PathVariable Long id) {
        User u = userRepo.findById(id).orElseThrow();
        // Transformam lista de BorrowRecords in lista de Book
        return u.getBorrowedRecords()
                .stream()
                .map(BorrowRecords::getBook)
                .collect(Collectors.toList());
    }
}
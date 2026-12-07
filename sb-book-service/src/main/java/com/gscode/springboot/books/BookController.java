package com.gscode.springboot.books;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository books;

    public BookController(BookRepository books) {
        this.books = books;
    }

    /** GET /api/books?name=Dune -> {"title":"Dune","author":"Frank Herbert","summary":"..."} */
    @GetMapping
    public Book lookup(@RequestParam String name) {
        if (name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name must not be blank");
        }
        return books.findByTitle(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No book named '" + name + "'"));
    }
}

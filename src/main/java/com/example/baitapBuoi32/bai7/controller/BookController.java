package com.example.baitapBuoi32.bai7.controller;

import com.example.baitapBuoi32.bai7.entity.Book;
import com.example.baitapBuoi32.bai7.services.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/books")

public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String author) {
        List<Book> result = bookService.searchByAuthor(author);
        return ResponseEntity.ok(result);
    }
}

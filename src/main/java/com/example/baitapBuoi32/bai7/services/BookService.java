package com.example.baitapBuoi32.bai7.services;

import com.example.baitapBuoi32.bai7.entity.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    public BookService() {
        // Mock dữ liệu (In-Memory)
        books.add(new Book(1, "Spring Boot Basics", "Nguyen Van A"));
        books.add(new Book(2, "Advanced Spring", "Nguyen Van A"));
        books.add(new Book(3, "Learning Java", "Tran Thi B"));
        books.add(new Book(4, "Clean Code", "Robert C. Martin"));
    }

    public List<Book> searchByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .toList();
    }
}

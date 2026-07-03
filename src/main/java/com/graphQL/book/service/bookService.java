package com.graphQL.book.service;

import com.graphQL.book.entity.Book;
import com.graphQL.book.repository.bookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class bookService {

    @Autowired
    private bookRepository repository;

    public List<Book> getBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Book getBookByName(String name) {
        return repository.findByName(name).orElse(null);
    }

    public List<Book> getBooksByAuthor(String author) {
        return repository.findByAuthor(author);
    }

    public Book addBook(String name, String author, Double price, Integer version) {

        return repository.save(Book.builder()
                .name(name)
                .author(author)
                .price(price)
                .version(version)
                .build()
        );
    }
}
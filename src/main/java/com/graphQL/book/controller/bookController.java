package com.graphQL.book.controller;

import com.graphQL.book.entity.Book;
import com.graphQL.book.service.bookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class bookController {

    @Autowired
    private bookService bookService;

    @QueryMapping
    public List<Book> books(){
        return bookService.getBooks();
    }

    @QueryMapping
    public Book bookById(@Argument Long id){
        return bookService.getBookById(id);
    }

    @QueryMapping
    public Book bookByName(@Argument String name){
        return bookService.getBookByName(name);
    }

    @QueryMapping
    public List<Book> booksByAuthor(@Argument String author){
        return bookService.getBooksByAuthor(author);
    }

    @MutationMapping
    public Book addBook(@Argument String name,
                        @Argument String author,
                        @Argument Double price,
                        @Argument Integer version){
        return bookService.addBook(name,author,price,version);
    }
}

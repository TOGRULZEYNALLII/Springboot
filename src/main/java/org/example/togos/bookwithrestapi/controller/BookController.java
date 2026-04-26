package org.example.togos.bookwithrestapi.controller;


import org.example.togos.bookwithrestapi.model.Book;
import org.example.togos.bookwithrestapi.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService BookService;

    public BookController(BookService bookService) {
        this.BookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return BookService.getAllBooks();
    }



    @GetMapping("/{id}")
    public String getBookById(@PathVariable Long id) {
        return BookService.getBookById(id);
    }

    //creating
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createBook(@RequestBody Book book) {
        BookService.createBook(book);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateBook(@RequestBody Book book) {
        BookService.updateBook(book);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBookById(@PathVariable int id) {
        BookService.deleteBookById(id);
    }


}

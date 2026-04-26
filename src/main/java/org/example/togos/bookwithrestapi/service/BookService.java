package org.example.togos.bookwithrestapi.service;

import org.example.togos.bookwithrestapi.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class BookService {
    int idCounter=0;
   private List<Book> books = new ArrayList<>();
//    public void setBooks(List<Book> books) {
//        this.books = books;
//    }
    public BookService(){
        books.add(new Book((int) idCounter++,"Book 1","Author 1",30));
        books.add(new Book((int) idCounter++,"Book 2","Author 2",20));
        books.add(new Book((int) idCounter++,"Book 3","Author 3",10));
    }
    public void createBook(Book book){
        book.setId(idCounter++);
        books.add(book);
    }

    public String getBookById(Long id){
            for (Book book : books) {
                if (book.getId() == id) {
                    return book.getTitle();
                }
            }
            return "Book not found";
    }


    public List<Book> getAllBooks() {
        return books;
    }

    public void updateBook(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == book.getId()) {
                books.set(i, book);
                return;
            }
        }
    }

    public void deleteBookById(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                return; // əlavə et
            }
        }
    }
}

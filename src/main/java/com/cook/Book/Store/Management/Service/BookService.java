package com.cook.Book.Store.Management.Service;

import com.cook.Book.Store.Management.entity.books;
import com.cook.Book.Store.Management.repo.Bookrepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private Bookrepository bookrepository;
    private List<books> myBooks = new ArrayList<>();

    public BookService(Bookrepository bookrepository) {
        this.bookrepository = bookrepository;
    }
    public void createBook(books book) {
        bookrepository.save(book);
    }

    public List<books> getAllBooks() {
        List<books> book = bookrepository.findAll();
        return book;
    }

    public books getBookById(Long bookId) {
        books book = bookrepository.findById(bookId).get();
        return book;
    }

    public books findbyId(Long bookId) {
        books book = bookrepository.findById(bookId).get();
        return book;
    }

    public void deleteBook(Long bookId) {

        bookrepository.deleteById(bookId);
    }

    public void addToMyBooks(Long id) {
        bookrepository.findById(id).ifPresent(myBooks::add);
    }

    public List<books> getMyBooks() {
        return myBooks;
    }

    public List<books> searchBook(String query) {
       return bookrepository.findByNameContainingIgnoreCase(query);
    }
}

package com.cook.Book.Store.Management.Controller;

import com.cook.Book.Store.Management.Service.BookService;
import com.cook.Book.Store.Management.entity.books;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@SessionAttributes("myBooks")
public class BookController {
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @ModelAttribute("myBooks")
    public List<books> initializeMyBooks() {
        return new ArrayList<>();
    }


    // handler method to handle list books request
    @GetMapping("/books")
    public String listBooks(Model model){
        List<books> book = bookService.getAllBooks();
        for(books bks : book){
            System.out.println(bks.getName());
        }
        model.addAttribute("books",book);
        return "books";
    }


    // handler method to handle new books
    @GetMapping("/books/new")
    public String newBooks(Model model){
        // book model object to store book from data
        books book = new books();
        model.addAttribute("book",book);
        return "create_book";
    }

    @PostMapping("/books")
    public String saveBooks(@ModelAttribute("book") books book, BindingResult result,
                            Model model){
        if(result.hasErrors()){
            model.addAttribute("book",book);
            return "create_book";
        }
        bookService.createBook(book);
        return "redirect:/books";
    }

    @GetMapping("/books/{bookId}/view")
    public String viewBook(@PathVariable("bookId") Long bookId,
                              Model model){
        books book = bookService.getBookById(bookId);
        model.addAttribute("books",book);
        return "view_book";
    }

    @PostMapping("/add-to-my-books/{id}")
    public String addToMyBooks(@PathVariable Long id) {
        bookService.addToMyBooks(id);
        return "redirect:/books";
    }

    @GetMapping("/my-books")
    public String listMyBooks(Model model) {
        List<books> myBook = bookService.getMyBooks();
        model.addAttribute("myBooks", myBook);
        return "myBooks";
    }

    @GetMapping("/books/{bookId}/delete")
    public String deleteBooks(@PathVariable("bookId") Long bookId){
        bookService.deleteBook(bookId);
        return "redirect:/books";
    }

    @GetMapping("/search")
    public String searchbooks(@RequestParam("query") String query, Model model){
        System.out.println("Search Query: " + query); // Debugging Line
        List<books> book = bookService.searchBook(query);
        System.out.println("Books Found: " + book.size()); // Debugging Line
        for (books bk : book) {
            System.out.println("Book Name: " + bk.getName());
            System.out.println("Author: " + bk.getAuthor());
            System.out.println("Price: " + bk.getPrice());
        }
        model.addAttribute("book",book);
        if (book.isEmpty()) {
            model.addAttribute("message", "No books found for: " + query);
        }
        return "search_books";
    }

}

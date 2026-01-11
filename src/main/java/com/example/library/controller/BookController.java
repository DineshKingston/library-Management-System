package com.example.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // Home page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Show Add Book page
    @GetMapping("/addBook")
    public String addBookForm() {
        return "add-book";
    }

    // Save Book
    @PostMapping("/saveBook")
    public String saveBook(Book book) {
        book.setStatus("AVAILABLE");
        bookRepository.save(book);
        return "redirect:/books";
    }

    // View all books
    @GetMapping("/books")
        public String viewBooks(
            Model model,
            @RequestParam(defaultValue = "0") int page) {

            Page<Book> booksPage = bookRepository.findAll(PageRequest.of(page, 5));

            model.addAttribute("books", booksPage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", booksPage.getTotalPages());

            return "book-list";
        }

    // Issue book
    @GetMapping("/issue/{id}")
    public String issueBook(@PathVariable Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null && book.getStatus().equals("AVAILABLE")) {
            book.setStatus("ISSUED");
            bookRepository.save(book);
        }
        return "redirect:/books";
    }

    // Return book
    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null && book.getStatus().equals("ISSUED")) {
            book.setStatus("AVAILABLE");
            bookRepository.save(book);
        }
        return "redirect:/books";
    }

    // Delete book 
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }

    @GetMapping("/search")
    public String searchBooks(
        @RequestParam String keyword,
        @RequestParam(defaultValue = "0") int page,
        Model model) {

    Page<Book> booksPage =
            bookRepository.findByBookNameContainingIgnoreCase(
                    keyword, PageRequest.of(page, 5));

    model.addAttribute("books", booksPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", booksPage.getTotalPages());
    model.addAttribute("keyword", keyword);

    return "book-list";
    }
}

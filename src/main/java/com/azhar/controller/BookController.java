package com.azhar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.azhar.entity.Book;
import com.azhar.service.BookService;

@Controller
@RequestMapping("/books")
public class BookController {
	


	    @Autowired
	    private BookService bookService;

	  

	    @GetMapping("/add")
	    public String showAddForm(Model model) {
	        model.addAttribute("book", new Book());
	        return "add-book";
	    }

	    @PostMapping("/add")
	    public String addBook(@ModelAttribute Book book) {
	        bookService.addBook(book);
	        return "redirect:/books";
	    }

	    @GetMapping("/edit/{id}")
	    public String showEditForm(@PathVariable Long id, Model model) {
	        model.addAttribute("book", bookService.getBookById(id));
	        return "edit-book";
	    }

	    @PostMapping("/update/{id}")
	    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
	        bookService.updateBook(id, book);
	        return "redirect:/books";
	    }

	    @GetMapping("/delete/{id}")
	    public String deleteBook(@PathVariable Long id) {
	        bookService.deleteBook(id);
	        return "redirect:/books";
	    }

	    @GetMapping("/issue/{id}")
	    public String issueBook(@PathVariable Long id) {
	        bookService.issueBook(id);
	        return "redirect:/books";
	    }

	    @GetMapping("/return/{id}")
	    public String returnBook(@PathVariable Long id) {
	        bookService.returnBook(id);
	        return "redirect:/books";
	    }

	  
	    @GetMapping
	    public String listBooks(Model model, Pageable pageable) {
	        Page<Book> bookPage = bookService.getPaginatedBooks(pageable);
	        model.addAttribute("bookPage", bookPage);
	        return "books";
	    }

	    @GetMapping("/search")
	    public String searchBooks(@RequestParam String keyword, Model model, Pageable pageable) {
	        Page<Book> bookPage = bookService.searchBooks(keyword, pageable);
	        model.addAttribute("bookPage", bookPage);
	        model.addAttribute("keyword", keyword);
	        return "books";
	    }


}

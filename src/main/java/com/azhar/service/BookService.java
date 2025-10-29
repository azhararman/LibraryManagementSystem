package com.azhar.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.azhar.entity.Book;

public interface BookService {
	    List<Book> getAllBooks();
	    Book addBook(Book book);
	    Book updateBook(Long id, Book book);
	    void deleteBook(Long id);
	    Book issueBook(Long id);
	    Book returnBook(Long id);
	    List<Book> searchBooks(String keyword);
	    List<Book> getAvailableBooks();
	    List<Book> getSubscriptionBooks();
	    Book getBookById(Long id);
	    Page<Book> getPaginatedBooks(Pageable pageable);
	    Page<Book> searchBooks(String keyword, Pageable pageable);


}

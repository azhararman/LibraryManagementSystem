package com.azhar.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.azhar.entity.Book;
import com.azhar.exception.BookNotFoundException;
import com.azhar.repository.BookRepository;
import com.azhar.service.BookService;
@Service
public class BookServiceImpl implements BookService {
  


	    @Autowired
	    private BookRepository bookRepo;

	    @Override
	    public List<Book> getAllBooks() {
	        return bookRepo.findAll();
	    }

	    @Override
	    public Book addBook(Book book) {
	        return bookRepo.save(book);
	    }

	    @Override
	    public Book updateBook(Long id, Book book) {
	        Book existing = bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException(id));
	        existing.setTitle(book.getTitle());
	        existing.setAuthor(book.getAuthor());
	        existing.setCategory(book.getCategory());
	        existing.setSubscriptionOnly(book.isSubscriptionOnly());
	        return bookRepo.save(existing);
	    }

	    @Override
	    public void deleteBook(Long id) {
	        bookRepo.deleteById(id);
	    }

	    @Override
	    public Book issueBook(Long id) {
	        Book book = bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException(id));
	        book.setIssued(true);
	        book.setIssueDate(LocalDate.now());
	        return bookRepo.save(book);
	    }

	    @Override
	    public Book returnBook(Long id) {
	        Book book = bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException(id));
	        book.setIssued(false);
	        book.setReturnDate(LocalDate.now());
	        return bookRepo.save(book);
	    }

	    @Override
	    public List<Book> searchBooks(String keyword) {
	        return bookRepo.findByTitleContainingIgnoreCase(keyword);
	    }

	    @Override
	    public List<Book> getAvailableBooks() {
	        return bookRepo.findByIssuedFalse();
	    }

	    @Override
	    public List<Book> getSubscriptionBooks() {
	        return bookRepo.findBySubscriptionOnlyTrue();
	    }
	    @Override
	    public Book getBookById(Long id) {
	        return bookRepo.findById(id)
	            .orElseThrow(() -> new BookNotFoundException(id));
	    }
	    @Override
	    public Page<Book> getPaginatedBooks(Pageable pageable) {
	        return bookRepo.findAll(pageable);
	    }

	    @Override
	    public Page<Book> searchBooks(String keyword, Pageable pageable) {
	        return bookRepo.findByTitleContainingIgnoreCase(keyword, pageable);
	    }

}

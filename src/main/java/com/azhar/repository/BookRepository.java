package com.azhar.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.azhar.entity.Book;

public interface BookRepository extends JpaRepository<Book,Long>{
	    List<Book> findByIssuedFalse();
	    List<Book> findBySubscriptionOnlyTrue();
	    List<Book> findByTitleContainingIgnoreCase(String keyword);
	    Book getBookById(Long id);
	    Page<Book> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);

}

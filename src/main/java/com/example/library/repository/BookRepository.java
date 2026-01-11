package com.example.library.repository;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByBookNameContainingIgnoreCase(String bookName);
    @Override
    Page<Book> findAll(Pageable pageable);
    Page<Book> findByBookNameContainingIgnoreCase(String keyword, Pageable pageable);
}

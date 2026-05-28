package com.example.session8.repository;

import com.example.session8.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBookRepository extends JpaRepository<Book, Long> {
    Book findByTitle(String title);
}

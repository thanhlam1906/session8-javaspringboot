package com.example.session8.repository;

import com.example.session8.model.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IReaderRepository extends JpaRepository<Reader, Long> {
    Reader findByEmail(String email);
}

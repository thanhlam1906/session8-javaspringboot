package com.example.session8.repository;

import com.example.session8.model.entity.BorrowTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBorrowRepository extends JpaRepository<BorrowTicket, Long> {
}

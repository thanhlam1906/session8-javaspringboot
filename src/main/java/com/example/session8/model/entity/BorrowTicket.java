package com.example.session8.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "borrow")
@Builder
public class BorrowTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @Column(name = "username", nullable = false)
    private String userName;
    @Column(name = "book_id", nullable = false)
    private Long bookId;
    @Enumerated(EnumType.STRING)
    private StatusTicket status;
    private LocalDateTime returnDate;
}

package com.example.session8.service;

import com.example.session8.exception.BookAlreadyReturnedException;
import com.example.session8.exception.ResourceNotFoundException;
import com.example.session8.model.dto.request.BorrowCreateDTO;
import com.example.session8.model.entity.Book;
import com.example.session8.model.entity.BorrowTicket;
import com.example.session8.model.entity.StatusTicket;
import com.example.session8.repository.IBookRepository;
import com.example.session8.repository.IBorrowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BorrowService {
    private final IBorrowRepository borrowRepository;
    private final IBookRepository bookRepository;

    public BorrowService(IBorrowRepository borrowRepository, IBookRepository bookRepository) {

        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
    }
    
    public BorrowTicket createBorrow(BorrowCreateDTO dto){
        BorrowTicket borrowTicket = BorrowTicket.builder().userName(dto.getUserName()).bookId(dto.getBookId()).build();
        return borrowRepository.save(borrowTicket);
    }

    public BorrowTicket returnBook(Long ticketId){
        BorrowTicket borrowTicket =
        borrowRepository.findById(ticketId).orElseThrow(()-> new ResourceNotFoundException("Khong tim thay phieu muon"));

        if(borrowTicket.getStatus() == StatusTicket.RETURNED){
            throw new BookAlreadyReturnedException("Sach da duoc tra");
        }
        borrowTicket.setStatus(StatusTicket.RETURNED);
        borrowTicket.setReturnDate(LocalDateTime.now());

        Book book = bookRepository.findById(borrowTicket.getBookId()).orElseThrow(()-> new ResourceNotFoundException("khong tim thay id sach"+ borrowTicket.getBookId()));
        book.setStock(book.getStock() +1);
        return borrowRepository.save(borrowTicket);
    }
}

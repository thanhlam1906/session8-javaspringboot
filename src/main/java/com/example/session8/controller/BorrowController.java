package com.example.session8.controller;

import com.cloudinary.api.ApiResponse;
import com.example.session8.model.dto.request.BorrowCreateDTO;
import com.example.session8.model.dto.response.ApiDataResponse;
import com.example.session8.model.entity.BorrowTicket;
import com.example.session8.service.BorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowService borrowService;
    @PostMapping
    public ResponseEntity<ApiDataResponse<BorrowTicket>> createBorrow(@Valid @RequestBody BorrowCreateDTO borrowCreateDTO){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiDataResponse.<BorrowTicket>builder().success(true).message("success").data(borrowService.createBorrow(borrowCreateDTO)).httpStatus(HttpStatus.CREATED).build());
    }

    @PatchMapping("/{id}/return")
    public ResponseEntity<ApiDataResponse<BorrowTicket>> returnBook(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiDataResponse.<BorrowTicket>builder().success(true).message("success").data(borrowService.returnBook(id)).httpStatus(HttpStatus.OK).build());
    }

}

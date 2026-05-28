package com.example.session8.controller;

import com.cloudinary.api.ApiResponse;
import com.example.session8.model.dto.request.BookCreateDTO;
import com.example.session8.model.dto.request.BookUpdateStockDTO;
import com.example.session8.model.dto.response.ApiDataResponse;
import com.example.session8.model.entity.Book;
import com.example.session8.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.sound.midi.MidiMessage;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Book>> createBook(@Valid @ModelAttribute BookCreateDTO bookCreateDTO){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Đăng ký sach " + bookCreateDTO.getTitle() + " thành công",
                bookService.createBook(bookCreateDTO),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Book>>> findAllBook(){
        return new ResponseEntity<>(new ApiDataResponse<>(true, "success", bookService.getAllBook(),HttpStatus.OK),HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> updateBook(@Valid @RequestBody BookUpdateStockDTO bookUpdateStockDTO, @PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiDataResponse<>(true, "success", bookService.updateBook(id, bookUpdateStockDTO),HttpStatus.OK));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> findBookById(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiDataResponse.<Book>builder()
                        .success(true)
                        .message("success")
                        .data(bookService.getBookById(id))
                        .httpStatus(HttpStatus.OK)
                        .build()
                );
    }
}

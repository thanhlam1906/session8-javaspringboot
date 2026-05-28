package com.example.session8.controller;

import com.example.session8.model.dto.request.ReaderCreateDTO;
import com.example.session8.model.dto.response.ApiDataResponse;
import com.example.session8.model.entity.Reader;
import com.example.session8.service.ReaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/readers")
@RequiredArgsConstructor
public class ReaderController {
    private final ReaderService readerService;
    @PostMapping
    public ResponseEntity<ApiDataResponse<Reader>> createReader(ReaderCreateDTO readerCreateDTO){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiDataResponse.<Reader>builder().success(true).message("success").data(readerService.createReader(readerCreateDTO)).httpStatus(HttpStatus.CREATED).build());
    }
}

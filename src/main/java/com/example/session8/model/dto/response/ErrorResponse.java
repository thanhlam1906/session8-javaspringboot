package com.example.session8.model.dto.response;

import lombok.*;

import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ErrorResponse {
    private HttpStatusCode code;
    private String message;
    private LocalDateTime timstamp;
    private Map<String, String> errors;
}

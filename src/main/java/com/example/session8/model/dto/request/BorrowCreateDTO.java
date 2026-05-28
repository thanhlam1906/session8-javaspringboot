package com.example.session8.model.dto.request;

import com.example.session8.custom_validator.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BorrowCreateDTO {
    @NotBlank
    private String userName;
    @ExistingBookId
    private Long bookId;
}

package com.example.session8.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookCreateDTO {
    @NotBlank
    @Size(min = 2, max = 50, message = "Gioi han ki tu 2-50")
    private String title;
    @NotBlank
    private String author;
    @Min(0)
    private Integer stock;
    private MultipartFile coverImage;
}

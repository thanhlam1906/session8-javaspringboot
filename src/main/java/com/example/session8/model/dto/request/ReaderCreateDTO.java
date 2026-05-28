package com.example.session8.model.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ReaderCreateDTO {
    @Email
    @NotBlank(message = "Khong duoc de trong email")
    private String email;
    @NotBlank(message = "Khong duoc de trong email")
    private String fullName;
    @Pattern(regexp = "^(0|\\+84)(\\d{9})$", message = "Số điện thoại không hợp lệ")
    private String phoneNumber;
    @NotBlank(message = "Khong duoc de trong dia chi")
    private String address;
    private MultipartFile avatarFile;
}

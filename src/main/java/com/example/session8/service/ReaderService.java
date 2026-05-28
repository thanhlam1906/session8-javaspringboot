package com.example.session8.service;

import com.example.session8.exception.EmailExistException;
import com.example.session8.exception.ImageFileEmptyException;
import com.example.session8.exception.InvalidImageFileException;
import com.example.session8.model.dto.request.ReaderCreateDTO;
import com.example.session8.model.entity.Reader;
import com.example.session8.repository.IReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public class ReaderService {
    private final IReaderRepository readerRepository;
    private final CloudinaryService cloudinaryService;

    public ReaderService(IReaderRepository readerRepository, CloudinaryService cloudinaryService) {
        this.readerRepository = readerRepository;
        this.cloudinaryService = cloudinaryService;
    }

    public Reader createReader(ReaderCreateDTO readerCreateDTO) {
        if(readerRepository.findByEmail(readerCreateDTO.getEmail()) != null){
            throw new EmailExistException("Email da ton tai");
        }
        MultipartFile file = readerCreateDTO.getAvatarFile();
        if(file == null || file.isEmpty()){
            throw new ImageFileEmptyException("Ban can updload file anh");
        }
        String fileName = file.getOriginalFilename();
        if(fileName == null || !fileName.matches("(?i).+\\.(png|jpg|jpeg)$")){
            throw new InvalidImageFileException("Chi cap nhan file anh duoi png, jpg, jpeg");
        }
        String imageUrl = cloudinaryService.uploadFile(file);
        Reader reader = Reader.builder()
                .email(readerCreateDTO.getEmail())
                .fullName(readerCreateDTO.getFullName())
                .phoneNumber(readerCreateDTO.getPhoneNumber())
                .address(readerCreateDTO.getAddress())
                .avatar(imageUrl)
                .build();
        return readerRepository.save(reader);
    }
}

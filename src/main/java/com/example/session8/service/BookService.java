package com.example.session8.service;

import com.example.session8.exception.BookTitleExistException;
import com.example.session8.exception.ImageFileEmptyException;
import com.example.session8.exception.ResourceNotFoundException;
import com.example.session8.model.dto.request.BookCreateDTO;
import com.example.session8.model.dto.request.BookUpdateStockDTO;
import com.example.session8.model.entity.Book;
import com.example.session8.repository.IBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {
    private  final IBookRepository bookRepository;
    private final String UPLOAD_DIR = System.getProperty("user.dir")+"/uploads";

    public List<Book> getAllBook(){
        List<Book> books = bookRepository.findAll();
        return books;
    }
    public Book createBook(BookCreateDTO dto){
        MultipartFile imageFile = dto.getCoverImage();
        if(imageFile == null || imageFile.isEmpty()){
            throw new ImageFileEmptyException("Chua co file anh");
        }
        String imageUrl = uploadLocal(imageFile);
        if (bookRepository.findByTitle(dto.getTitle()) != null){
            throw new BookTitleExistException("Title ton tai");
        }
        Book book = Book.builder().author(dto.getAuthor())
                .title(dto.getTitle())
                .stock(dto.getStock())
                .coverUrl(imageUrl)
                .build();
        return bookRepository.save(book);

    }

    public Book getBookById(Long id){
        return bookRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("khong tim thay id" + id));
    }

    public Book updateBook(Long id, BookUpdateStockDTO dto){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("khong tim thay id: " + id));
        book.setStock(dto.getStock());
        return bookRepository.save(book);
    }

    private String uploadLocal(MultipartFile imageFile) {
        String fileName = UUID.randomUUID().toString()+"_"+imageFile.getOriginalFilename();
        File parent = new File(UPLOAD_DIR);
        File destination = new File(UPLOAD_DIR+ "/" + fileName);
        if(!parent.exists()){
            parent.mkdir();
        }
        try{
            imageFile.transferTo(destination);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return destination.getAbsolutePath();
    }
}

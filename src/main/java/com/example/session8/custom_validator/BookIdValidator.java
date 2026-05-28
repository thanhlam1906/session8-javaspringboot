package com.example.session8.custom_validator;

import com.example.session8.repository.IBookRepository;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookIdValidator implements ConstraintValidator<ExistingBookId,Long> {
    @Autowired
    private IBookRepository bookRepository;

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if(value == null){
            return false;
        }
        return bookRepository.existsById(value);
    }
}

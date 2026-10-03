package ru.narseev.MySecondTestSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.narseev.MySecondTestSpringBoot.exception.ValidationFailedException;

@Slf4j
@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException {
        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors().forEach(error ->
                    log.error("Ошибка bindingResult: {}", error.getDefaultMessage()));
            String errorMessage = bindingResult.getFieldError().toString();
            log.error("Validation failed: {}", errorMessage);
            throw new ValidationFailedException(errorMessage);
        }
    }
}

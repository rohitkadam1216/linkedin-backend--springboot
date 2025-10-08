package com.personalProject.linkedInProject.userService.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> badRequestHandler(BadRequestException e){
        ApiError apiError = new ApiError(e.getLocalizedMessage() , HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(apiError , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler (ResourceNotfoundException.class)
    public ResponseEntity<ApiError> handleException(ResourceNotfoundException e){
        ApiError apiError = new ApiError(e.getLocalizedMessage() , HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(apiError , HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PasswordIncorrectException.class)
    public ResponseEntity<ApiError> passwordIncorrect(PasswordIncorrectException e){
        ApiError apiError = new ApiError(e.getLocalizedMessage() , HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(apiError , HttpStatus.BAD_REQUEST);
    }
}

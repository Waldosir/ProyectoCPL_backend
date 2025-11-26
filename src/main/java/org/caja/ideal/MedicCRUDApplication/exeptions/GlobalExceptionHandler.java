package org.caja.ideal.MedicCRUDApplication.exeptions;

import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.validation.FieldError;
import java.util.stream.Collectors;

import org.caja.ideal.MedicCRUDApplication.api.ApiResponseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ApiResponseException> usernameAlreadyExistsException(UsernameAlreadyExistsException exception) {
        ApiResponseException apiResponseException = new ApiResponseException(exception.getMessage(), exception.getCode(), exception.getHttp());
        return ResponseEntity.status(exception.getHttp()).body(apiResponseException);
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ApiResponseException> apiResponseException(ExpiredJwtException exception) {
        ApiResponseException apiResponseException = new ApiResponseException(exception.getMessage(), HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(apiResponseException.getHttp()).body(apiResponseException);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseException> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errors = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        ApiResponseException apiResponseException = new ApiResponseException(errors.isEmpty() ? "Validation failed" : errors, HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(apiResponseException.getHttp()).body(apiResponseException);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponseException> handleResponseStatusException(ResponseStatusException ex) {
        String msg = ex.getReason() != null ? ex.getReason() : ex.getMessage();
    org.springframework.http.HttpStatus httpStatus = org.springframework.http.HttpStatus.resolve(ex.getStatusCode().value());
    if (httpStatus == null) httpStatus = org.springframework.http.HttpStatus.BAD_REQUEST;
    ApiResponseException apiResponseException = new ApiResponseException(msg, httpStatus.value(), httpStatus);
    return ResponseEntity.status(apiResponseException.getHttp()).body(apiResponseException);
    }

}

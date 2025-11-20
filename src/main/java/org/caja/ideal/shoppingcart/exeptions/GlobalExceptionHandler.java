package org.caja.ideal.shoppingcart.exeptions;

import io.jsonwebtoken.ExpiredJwtException;
import org.caja.ideal.shoppingcart.api.ApiResponseException;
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

}

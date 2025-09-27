package com.mani.springRestApi.ExceptionController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;                 // <-- also add this
import org.springframework.web.bind.MethodArgumentNotValidException; // <-- correct import
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.mani.springRestApi.Exceptions.ApiErrorResponse;
import com.mani.springRestApi.Exceptions.EmployNotFoundException;

@RestControllerAdvice
public class EmployControllerAdvice {

    @ExceptionHandler(EmployNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(EmployNotFoundException ex) {
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .header("error info", "the employ not found")
                             .body(apiErrorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException me) {
        Map<String, String> errors = new HashMap<>();

        me.getBindingResult()
          .getAllErrors()
          .forEach(error -> {
              String fieldName = ((FieldError) error).getField();
              String message = error.getDefaultMessage();
              errors.put(fieldName, message);
          });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .header("error info", "validations are failed")
                             .body(errors);
    }
}

package com.starcue.api.StarCueApi.common;

import com.starcue.api.StarCueApi.spot.exception.SpotNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(SpotNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSpotNotFound(
        SpotNotFoundException ex,
        HttpServletRequest request
    ) {
        ErrorResponse body = ErrorResponse.of(
            HttpStatus.NOT_FOUND,
            ex.getMessage(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
        MethodArgumentNotValidException ex,
        HttpServletRequest request
        ) {
            String message = ex.getBindingResult().getFieldErrors().stream()
                .map(this::formatFieldError)
                .collect(Collectors.joining("; "));
            if (message.isBlank()) {
                message = "Validation failed";
            }
            ErrorResponse body = ErrorResponse.of(
                HttpStatus.BAD_REQUEST,
                message, 
                request.getRequestURI()
            );
            
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }

        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<ErrorResponse> handleNotReadable(
            HttpMessageNotReadableException ex,
            HttpServletRequest request
        ) {
            ErrorResponse body = ErrorResponse.of(HttpStatus.BAD_REQUEST,
                "Malformed JSON request body",
                request.getRequestURI()
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }

        @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ResponseEntity<ErrorResponse> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request
        ) {
            String message = ex.getName() + ": invalid value '" + ex.getValue() + "'";
            ErrorResponse body = ErrorResponse.of(
                HttpStatus.BAD_REQUEST,
                message,
                request.getRequestURI()
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }

        private String formatFieldError(FieldError error) {
            return error.getField() + ": " + error.getDefaultMessage();
        }
    
}

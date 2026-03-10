package com.example.javaeelab5.exception;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StudentNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleStudentNotFound(StudentNotFoundException ex, HttpServletRequest request){ return buildError(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI()); }
    @ExceptionHandler(UserNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleUserNotFound(UserNotFoundException ex, HttpServletRequest request){ return buildError(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI()); }
    @ExceptionHandler({DuplicateStudentEmailException.class, DuplicateUserEmailException.class}) @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleDuplicateEmail(RuntimeException ex, HttpServletRequest request){ return buildError(HttpStatus.CONFLICT, ex.getMessage(), request.getRequestURI()); }
    @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request){
        ApiErrorResponse r = buildError(HttpStatus.BAD_REQUEST, "Validation failed", request.getRequestURI());
        Map<String,String> m = new LinkedHashMap<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) m.put(fe.getField(), fe.getDefaultMessage());
        r.setValidationErrors(m); return r;
    }
    @ExceptionHandler({HttpMessageNotReadableException.class, ConstraintViolationException.class, IllegalArgumentException.class}) @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleBadRequest(Exception ex, HttpServletRequest request){ return buildError(HttpStatus.BAD_REQUEST, ex.getMessage(), request.getRequestURI()); }
    @ExceptionHandler(Exception.class) @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleUnexpected(Exception ex, HttpServletRequest request){ return buildError(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error", request.getRequestURI()); }
    private ApiErrorResponse buildError(HttpStatus status, String message, String path){ return new ApiErrorResponse(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, path); }
}

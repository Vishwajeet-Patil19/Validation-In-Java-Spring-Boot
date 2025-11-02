package com.jeet.ValidationExample.exception;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jeet.ValidationExample.response.ValidationResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<List<ValidationResponse>> handleProductValidationException(MethodArgumentNotValidException ex) {
		List<ValidationResponse> err = new ArrayList<>();
		for (Object error : ex.getBindingResult().getAllErrors()) {
			FieldError fErr = (FieldError)error;
			ValidationResponse vr = new ValidationResponse(fErr.getDefaultMessage(),fErr.getField(), fErr.getRejectedValue());
			err.add(vr);
		}
		return new ResponseEntity<List<ValidationResponse>>(err, HttpStatus.BAD_REQUEST);
	}
	
//	@ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error ->
//            errors.put(error.getField(), error.getDefaultMessage())
//        );
//
//        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//    }

}

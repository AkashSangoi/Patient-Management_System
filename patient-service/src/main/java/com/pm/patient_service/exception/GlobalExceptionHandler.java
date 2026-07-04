package com.pm.patient_service.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;



@ControllerAdvice
public class GlobalExceptionHandler {

public static Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException ex){
        Map<String,String >errors  = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->errors.put(error.getField(),error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>> handleEmailValidationException(EmailAlreadyExistsException ex){
        Map<String,String >errors  = new HashMap<>();
        log.warn("Email Already Exists {} "+ex.getMessage());
        errors.put("message","Email Id Already Exists");
        return ResponseEntity.badRequest().body(errors);
    }


    @ExceptionHandler(PatientNotExistsException.class)
    public ResponseEntity<Map<String,String>> handlePatientException(PatientNotExistsException ex){
        Map<String,String >errors  = new HashMap<>();
        log.warn("Patient Not Exists {} "+ex.getMessage());
        errors.put("message","Patient Not Found");
        return ResponseEntity.badRequest().body(errors);
    }
}

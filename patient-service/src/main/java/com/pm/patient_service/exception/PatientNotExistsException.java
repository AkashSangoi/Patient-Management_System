package com.pm.patient_service.exception;

public class PatientNotExistsException extends RuntimeException {
    public PatientNotExistsException(String message) {
        super(message);
    }
}

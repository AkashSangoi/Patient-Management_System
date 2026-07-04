package com.pm.patient_service.controller;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.dto.validator.CreatePatientValidator;
import com.pm.patient_service.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.groups.Default;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@Tag(name = "Patient API", description = "Operations related to patients")
@RequestMapping("/api/v1/patients") //http://localhost:4000/api/v1/patients/*
public class PatientController {
    private PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @Operation(method = "POST", summary = "Register a patient")
    @PostMapping("/add-patient")
    public ResponseEntity<PatientResponseDTO> addPatient(@Validated({Default.class, CreatePatientValidator.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO responseDTOResponseEntity = patientService.addPatient(patientRequestDTO);
        return ResponseEntity.status(201).body(responseDTOResponseEntity);
    }

    @Operation(method = "GET", summary = "Getting Details of All Patients")
    @GetMapping("/get-all-patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        List<PatientResponseDTO> patientResponseDTOList = patientService.getPatients();

        return ResponseEntity.ok().body(patientResponseDTOList);
    }

    @Operation(method = "PUT", summary = "Updating Details of Patients")
    @PutMapping("/update-patient-details/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatientDetails(@PathVariable UUID id, @Validated(Default.class) @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO responseDTO = patientService.updatePatientDetails(id, patientRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(method = "DELETE", summary = "Deleting Details of Patients")
    @DeleteMapping("/delete-patient-details/{id}")
    public ResponseEntity<Void> deletePatientDetails(@PathVariable UUID id) {
        patientService.deletePatientDetails(id);
        return ResponseEntity.noContent().build();
    }
}

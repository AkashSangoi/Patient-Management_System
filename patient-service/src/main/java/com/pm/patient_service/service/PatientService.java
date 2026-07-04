package com.pm.patient_service.service;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.exception.EmailAlreadyExistsException;
import com.pm.patient_service.exception.PatientNotExistsException;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PatientService {
    private static final Logger log = LoggerFactory.getLogger(PatientService.class);
    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getPatients() {
        //get All the patients from the database
        List<Patient> patients = patientRepository.findAll();

        //Map the patient with patient Dto using stream
        List<PatientResponseDTO> patientResponseDTOList = patients.stream().
                map(PatientMapper::toDTO)  // (patient->PatientMapper.toDTO(patient))
                .toList();

        return patientResponseDTOList;
    }


    public PatientResponseDTO addPatient(PatientRequestDTO patientRequestDTO) {
        //Error handling : check the patient already exists
        if (patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("A Patient with " + patientRequestDTO.getEmail() + " already exists ");
        }
        Patient patient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));
        return PatientMapper.toDTO(patient);
    }


    public PatientResponseDTO updatePatientDetails(UUID id, PatientRequestDTO patientRequestDTO) {

        Patient patient = patientRepository.findById(id).orElseThrow(() -> new PatientNotExistsException("Patient Doesn't Exists"));

        if (patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(),id)) {
            throw new EmailAlreadyExistsException("A Patient with " + patientRequestDTO.getEmail() + " already exists ");
        }

        patient.setName(patientRequestDTO.getName());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setEmail(patientRequestDTO.getEmail());

        Patient updatedPatient =  patientRepository.save(patient);
        return PatientMapper.toDTO(updatedPatient);

    }

    public void deletePatientDetails(UUID id) {
        Patient patient = patientRepository.findById(id).
                orElseThrow(() -> new PatientNotExistsException("Patient Doesn't Exists"));
    }


}

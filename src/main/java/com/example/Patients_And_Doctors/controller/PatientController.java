package com.example.Patients_And_Doctors.controller;

import com.example.Patients_And_Doctors.dto.PatientDTO;
import com.example.Patients_And_Doctors.model.Patient;
import com.example.Patients_And_Doctors.service.PatientService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")

public class PatientController {
    private final PatientService patientService;
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<PatientDTO> getPatients() {
        return patientService.getAllPatients().stream().
                map(p -> new PatientDTO(p.getId(),p.getFullName(),p.getPersonalNumber())).
                collect(Collectors.toList());
    }

    @PostMapping
    public PatientDTO createPatient(@RequestBody PatientDTO patientDTO) {
        Patient patient = new Patient();
        patient.setFullName(patientDTO.getFullName());
        patient.setPersonalNumber(patientDTO.getPersonalNumber());
        Patient saved = patientService.createPatient(patient);
        return new PatientDTO(saved.getId(), saved.getFullName(), saved.getPersonalNumber());
    }
}
package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.model.Patient;
import java.util.Optional;
import java.util.List;


public interface PatientService {
    List<Patient> findAllPatients();
    Optional<Patient> findPatientById(Long id);
    Patient createPatient(Patient patient);
    void deletePatient(Long id);
    Optional<Patient> findPatientByPersonalNumber(String personalNumber);
}
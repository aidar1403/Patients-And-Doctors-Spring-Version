package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.model.Patient;
import com.example.Patients_And_Doctors.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public void addPatient(Patient patient) {
        patientRepository.save(patient);
    }
    public void deletePatient(int id) {
        patientRepository.deleteById(id);
    }
}
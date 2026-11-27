package com.example.Patients_And_Doctors.repository;

import com.example.Patients_And_Doctors.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
}

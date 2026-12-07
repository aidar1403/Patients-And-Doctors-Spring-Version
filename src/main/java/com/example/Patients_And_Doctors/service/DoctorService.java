package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.model.Doctor;
import java.util.List;
import java.util.Optional;

public interface DoctorService {
 List<Doctor> getAllDoctors();
 Optional<Doctor> GetDoctorById(Long id);
 Doctor createDoctor(Doctor doctor);
 void deleteDoctor(Long id);
 Optional<Doctor> findDoctorByLogin(String login);
}


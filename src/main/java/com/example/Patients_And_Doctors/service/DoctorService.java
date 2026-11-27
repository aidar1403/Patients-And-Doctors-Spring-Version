package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.model.Doctor;
import java.util.List;
import com.example.Patients_And_Doctors.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;


    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    public void addDoctor(Doctor doctor) {
        doctorRepository.save(doctor);
    }
    public void deleteDoctor(int id) {
        doctorRepository.deleteById(id);
    }
}


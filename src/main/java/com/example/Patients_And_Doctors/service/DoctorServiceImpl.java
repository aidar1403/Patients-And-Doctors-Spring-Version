package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.dto.DoctorDTO;
import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;
    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    @Override
    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);

    }

    @Override
    public Optional<Doctor> findDoctorByLogin(String login) {
        return doctorRepository.findByLogin(login);
    }
}

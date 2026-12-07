package com.example.Patients_And_Doctors.controller;

import com.example.Patients_And_Doctors.dto.DoctorDTO;
import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<DoctorDTO> getDoctors() {
        return doctorService.getAllDoctors().stream()
                .map(doc -> new DoctorDTO(doc.getId(), doc.getFullName(), doc.getSpecialty()))
                .collect(Collectors.toList());
    }

    @PostMapping
    public DoctorDTO createDoctor(@RequestBody Doctor doctor) {
        Doctor saved =  doctorService.createDoctor(doctor);
        return new DoctorDTO(saved.getId(), saved.getFullName(), saved.getSpecialty());
    }
}

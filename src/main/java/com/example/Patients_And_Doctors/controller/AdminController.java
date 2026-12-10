package com.example.Patients_And_Doctors.controller;

import com.example.Patients_And_Doctors.dto.DoctorDTO;
import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.service.DoctorService;
import com.example.Patients_And_Doctors.service.PatientService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final DoctorService doctorService;
    private final PasswordEncoder passwordEncoder;
public AdminController(DoctorService doctorService, PasswordEncoder passwordEncoder) {
    this.doctorService = doctorService;
    this.passwordEncoder = passwordEncoder;
}
@GetMapping("/doctors/new")
    public String showCreateForm(Model model) {
        model.addAttribute("doctor", new DoctorDTO());
        return "admin/create-doctor";
    }

    @PostMapping("/doctors/save")
    public String saveDoctor(@ModelAttribute("doctor") DoctorDTO doctorDTO) {
    Doctor doctor = new Doctor();
    doctor.setFullName(doctorDTO.getFullName());
    doctor.setSpecialty(doctorDTO.getSpecialty());
    doctor.setLogin(doctorDTO.getLogin());
    doctor.setPassword(passwordEncoder.encode(doctorDTO.getPassword()));
    doctor.setRole("ROLE_DOCTOR");

    doctorService.createDoctor(doctor);
    return "redirect:/dashboard?success";
    }
    @GetMapping("/doctors")
    public String showDoctorsList(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "admin/doctors-list";
    }

    @PostMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id)
                .orElseThrow(() -> new RuntimeException("Врач не найден"));
        if ("admin".equals(doctor.getLogin())) {
            return "redirect:/admin/doctors?errorCannotDeleteAdmin";
        }

        doctorService.deleteDoctor(id);
        return "redirect:/admin/doctors";
    }
}

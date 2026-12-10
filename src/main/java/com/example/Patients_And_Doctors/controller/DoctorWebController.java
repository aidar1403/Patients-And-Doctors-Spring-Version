package com.example.Patients_And_Doctors.controller;

import com.example.Patients_And_Doctors.model.Appointment;
import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.repository.DoctorRepository;
import com.example.Patients_And_Doctors.service.AppointmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/doctor")
public class DoctorWebController {

    private final DoctorRepository doctorRepository;
    private final AppointmentService appointmentService;

    public DoctorWebController(DoctorRepository doctorRepository, AppointmentService appointmentService) {
        this.doctorRepository = doctorRepository;
        this.appointmentService = appointmentService;
    }

    // 1. Показать список записей к текущему врачу
    @GetMapping("/dashboard")
    public String doctorDashboard(Model model, Principal principal) {
        // Получаем логин текущего залогиненного врача
        String login = principal.getName();
        Doctor doctor = doctorRepository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Врач не найден"));

        // Получаем записи только для этого врача
        List<Appointment> appointments = appointmentService.getAppointmentsByDoctor(doctor.getId());

        model.addAttribute("doctor", doctor);
        model.addAttribute("appointments", appointments);
        return "doctor/dashboard"; // HTML-файл
    }

    // 2. Подтвердить запись
    @PostMapping("/appointments/{id}/confirm")
    public String confirmAppointment(@PathVariable Long id) {
        appointmentService.confirmAppointment(id);
        return "redirect:/doctor/dashboard";
    }

    // 3. Отменить запись
    @PostMapping("/appointments/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return "redirect:/doctor/dashboard";
    }

    // 4. Написать лечение
    @PostMapping("/appointments/{id}/treatment")
    public String writeTreatment(@PathVariable Long id, @RequestParam String notes) {
        appointmentService.writeTreatment(id, notes);
        return "redirect:/doctor/dashboard";
    }
}
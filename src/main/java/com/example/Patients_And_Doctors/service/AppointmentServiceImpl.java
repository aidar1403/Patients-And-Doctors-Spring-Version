package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.model.Appointment;
import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.model.Patient;
import com.example.Patients_And_Doctors.repository.AppointmentRepository;
import com.example.Patients_And_Doctors.repository.DoctorRepository;
import com.example.Patients_And_Doctors.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  DoctorRepository doctorRepository,
                                  PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);

    }

    @Override
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    @Override
    public Appointment createAppointment(Long doctorId, Long patientId, LocalDateTime time) {
        if (appointmentRepository.existsByDoctorIdAndAppointmentTime(doctorId, time)) {
            throw new RuntimeException("Это время уже занято! Выберите другое.");
        }
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor is not found"));
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient is not found"));
        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentTime(time);
        appointment.setStatus("PENDING");

        return appointmentRepository.save(appointment);
    }
    @Override
    public void confirmAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));
        appointment.setStatus("CONFIRMED");
        appointmentRepository.save(appointment);
    }
    @Override
    public void cancelAppointment(Long appointmentId) {
        appointmentRepository.deleteById(appointmentId);
    }
    @Override
    public void writeTreatment(Long appointmentId, String notes) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Запись не найдена"));

        appointment.setNotes(notes);
        appointment.setStatus("COMPLETED"); // Прием завершен
        appointmentRepository.save(appointment);
    }
}
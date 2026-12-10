package com.example.Patients_And_Doctors.service;

import com.example.Patients_And_Doctors.model.Appointment;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {
    List<Appointment> getAppointmentsByDoctor(Long doctorId);
    List<Appointment> getAppointmentsByPatient(Long patientId);
    Appointment createAppointment(Long doctorId, Long patientId, LocalDateTime time);
    void confirmAppointment(Long appointmentId);
    void cancelAppointment(Long appointmentId);
    void writeTreatment(Long appointmentId, String notes);
}

package com.example.Patients_And_Doctors.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    private LocalDateTime appointmentTime;

    private String status;

    @Column(length = 1000)
    private String notes;

    public Appointment() {}

    public Appointment(Doctor doctor, Patient patient, LocalDateTime appointmentTime, String status, String notes) {
        this.doctor = doctor;
        this.patient = patient;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.notes = notes;
    }

    public Long getId() {return id;}
    public Doctor getDoctor() {return doctor;}
    public Patient getPatient() {return patient;}
    public LocalDateTime getAppointmentTime() {return appointmentTime;}
    public String getStatus() {return status;}
    public String getNotes() {return notes;}

    public void setId(Long id) {this.id = id;}
    public void setDoctor(Doctor doctor) {this.doctor = doctor;}
    public void setPatient(Patient patient) {this.patient = patient;}
    public void setAppointmentTime(LocalDateTime AppointmentTime) {this.appointmentTime = AppointmentTime;}
    public void setStatus(String status) {this.status = status;}
    public void setNotes(String notes) {this.notes = notes;}
}

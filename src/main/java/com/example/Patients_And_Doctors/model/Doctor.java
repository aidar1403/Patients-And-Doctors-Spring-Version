package com.example.Patients_And_Doctors.model;

import jakarta.persistence.*;

@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullName;
    private String specialty;

    public Doctor() {}

    public Doctor(int id, String fullName, String specialty) {
        this.id = id;
        this.fullName = fullName;
        this.specialty = specialty;
    }
    public int getId() {return id;}
    public String getFullName() {return fullName;}
    public String getSpecialty() {return specialty;}

    public void setId(int id) {this.id = id;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setSpecialty(String specialty) {this.specialty = specialty;}
}

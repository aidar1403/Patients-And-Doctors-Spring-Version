package com.example.Patients_And_Doctors.model;

import jakarta.persistence.*;

@Entity
public class Patient{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    @Column(unique = true)
    private String personalNumber;

    public Patient() {}

    public Patient(Long id, String fullName, String personalNumber) {
        this.id = id;
        this.fullName = fullName;
        this.personalNumber = personalNumber;
    }
    public Long getId() {return id;}
    public String getFullName() {return fullName;}
    public String getPersonalNumber() {return personalNumber;}

    public void setId(Long id) {this.id = id;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setPersonalNumber(String personalNumber) {this.personalNumber = personalNumber;}
}


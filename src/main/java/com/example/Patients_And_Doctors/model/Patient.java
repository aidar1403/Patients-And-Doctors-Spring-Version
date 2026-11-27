package com.example.Patients_And_Doctors.model;

import jakarta.persistence.*;

@Entity
public class Patient{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullName;
    private String disease;

    public Patient() {}

    public Patient(int id, String fullName, String disease){
        this.id = id;
        this.fullName = fullName;
        this.disease = disease;
    }
    public int getId() {return id;}
    public String getFullName() {return fullName;}
    public String getDisease() {return disease;}

    public void setId(int id) {this.id = id;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setDisease(String disease) {this.disease = disease;}
}


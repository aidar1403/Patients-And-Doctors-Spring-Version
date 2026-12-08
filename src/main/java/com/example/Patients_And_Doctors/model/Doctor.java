package com.example.Patients_And_Doctors.model;

import jakarta.persistence.*;

@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String specialty;
    private String login;
    private String password;

    private String role = "ROLE_DOCTOR";

    public Doctor() {}

    public Doctor(Long id, String fullName, String specialty, String login, String password) {
        this.id = id;
        this.fullName = fullName;
        this.specialty = specialty;
        this.login = login;
        this.password = password;
    }
    public Long getId() {return id;}
    public String getFullName() {return fullName;}
    public String getSpecialty() {return specialty;}
    public String getLogin() {return login;}
    public String getPassword() {return password;}
    public String getRole() {return role;}

    public void setId(Long id) {this.id = id;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setSpecialty(String specialty) {this.specialty = specialty;}
    public void setLogin(String login) {this.login = login;}
    public void setPassword(String password) {this.password = password;}
    public void setRole(String role) {this.role = role;}
}

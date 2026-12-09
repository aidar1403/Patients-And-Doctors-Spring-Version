package com.example.Patients_And_Doctors.dto;

public class DoctorDTO {
    private Long id;
    private String fullName;
    private String specialty;
    private String login;
    private String password;


    public DoctorDTO(){}

    public DoctorDTO(Long id, String fullName, String specialty) {
        this.id = id;
        this.fullName = fullName;
        this.specialty = specialty;
    }

    public DoctorDTO(Long id, String fullName, String specialty, String login, String password) {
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

    public void setId(Long id) {this.id = id;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setSpeciality(String speciality) {this.specialty = speciality;}
    public void setLogin(String login) {this.login = login;}
    public void setPassword(String password) {this.password = password;}
}


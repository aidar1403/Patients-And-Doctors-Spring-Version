package com.example.Patients_And_Doctors.dto;

public class DoctorDTO {
    private Long id;
    private String fullName;
    private String speciality;

    public DoctorDTO(){}

    public DoctorDTO(Long id, String fullName, String speciality) {
        this.id = id;
        this.fullName = fullName;
        this.speciality = speciality;
    }
    public Long getId() {return id;}
    public String getFullName() {return fullName;}
    public String getSpeciality() {return speciality;}
    public void setId(Long id) {this.id = id;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setSpeciality(String speciality) {this.speciality = speciality;}
}


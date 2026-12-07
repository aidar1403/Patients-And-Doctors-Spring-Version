package com.example.Patients_And_Doctors.repository;

import com.example.Patients_And_Doctors.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    Optional<Doctor> findByLogin(String login);
}

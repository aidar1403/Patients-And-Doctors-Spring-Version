package com.example.Patients_And_Doctors.Config;

import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.repository.DoctorRepository;
import com.example.Patients_And_Doctors.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner{
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(DoctorRepository doctorRepository, PasswordEncoder passwordEncoder) {
        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if(doctorRepository.findByLogin("admin").isEmpty()){
            Doctor admin = new Doctor();
            admin.setFullName("Admin");
            admin.setSpecialty("Admin");
            admin.setLogin("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            doctorRepository.save(admin);
            System.out.println("Админ создан! Логин: admin, Пароль: admin123");
        }
    }
}

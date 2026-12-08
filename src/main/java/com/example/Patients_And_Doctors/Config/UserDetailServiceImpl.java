package com.example.Patients_And_Doctors.Config;

import com.example.Patients_And_Doctors.model.Doctor;
import com.example.Patients_And_Doctors.repository.DoctorRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailServiceImpl implements UserDetailsService{
    private final DoctorRepository doctorRepository;
    public UserDetailServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Doctor doctor = doctorRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("User is not found"));
        return User.builder()
                .username(doctor.getLogin())
                .password(doctor.getPassword())
                .roles(doctor.getRole().replace("ROLE_",""))
                .build();
    }
}

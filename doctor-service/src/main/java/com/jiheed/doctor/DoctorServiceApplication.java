package com.jiheed.doctor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.jiheed.doctor.entities.Doctor;
import com.jiheed.doctor.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class DoctorServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DoctorServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(DoctorRepository doctorRepository) {
        return args -> {
            doctorRepository.save(new Doctor(null, "Dr. House", "Cardiology", "house@hospital.com"));
            doctorRepository.save(new Doctor(null, "Dr. Strange", "Neurology", "strange@hospital.com"));
        };
    }
}

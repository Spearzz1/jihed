package com.jiheed.patient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.jiheed.patient.entities.Patient;
import com.jiheed.patient.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class PatientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(PatientRepository patientRepository) {
        return args -> {
            patientRepository.save(new Patient(null, "John", "Doe", "john@gmail.com"));
            patientRepository.save(new Patient(null, "Jane", "Smith", "jane@gmail.com"));
            patientRepository.save(new Patient(null, "Ahmed", "Ben Ali", "ahmed@gmail.com"));
        };
    }
}

package com.jiheed.appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import com.jiheed.appointment.entities.Appointment;
import com.jiheed.appointment.repository.AppointmentRepository;
import org.springframework.boot.CommandLineRunner;
import java.util.Date;

@SpringBootApplication
@EnableFeignClients
public class AppointmentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppointmentServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(AppointmentRepository appointmentRepository) {
        return args -> {
            // Inserting dummy appointments assuming Patient ID 1 and Doctor ID 1 exist
            appointmentRepository.save(new Appointment(null, new Date(), "PENDING", 1L, 1L));
        };
    }
}

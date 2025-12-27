package com.jiheed.appointment.clients;

import com.jiheed.appointment.dto.DoctorDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "doctor-service")
public interface DoctorRestClient {
    @GetMapping("/doctors/{id}")
    DoctorDTO getDoctor(@PathVariable Long id);
}

package com.jiheed.appointment.clients;

import com.jiheed.appointment.dto.PatientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "patient-service")
public interface PatientRestClient {
    @GetMapping("/patients/{id}")
    PatientDTO getPatient(@PathVariable Long id);
}

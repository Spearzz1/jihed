package com.jiheed.patient.web;

import com.jiheed.patient.dto.PatientDTO;
import com.jiheed.patient.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/patients")
@AllArgsConstructor
public class PatientRestController {
    private PatientService patientService;

    @GetMapping
    public List<PatientDTO> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public PatientDTO getPatient(@PathVariable Long id) {
        return patientService.getPatient(id);
    }

    @PostMapping
    public PatientDTO savePatient(@RequestBody PatientDTO patientDTO) {
        return patientService.savePatient(patientDTO);
    }
}

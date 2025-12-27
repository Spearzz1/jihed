package com.jiheed.patient.service;

import com.jiheed.patient.dto.PatientDTO;
import java.util.List;

public interface PatientService {
    PatientDTO savePatient(PatientDTO patientDTO);

    PatientDTO getPatient(Long id);

    List<PatientDTO> getAllPatients();
}

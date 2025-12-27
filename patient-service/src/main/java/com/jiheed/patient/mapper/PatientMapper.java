package com.jiheed.patient.mapper;

import com.jiheed.patient.dto.PatientDTO;
import com.jiheed.patient.entities.Patient;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {
    public PatientDTO fromPatient(Patient patient) {
        PatientDTO patientDTO = new PatientDTO();
        BeanUtils.copyProperties(patient, patientDTO);
        return patientDTO;
    }

    public Patient fromPatientDTO(PatientDTO patientDTO) {
        Patient patient = new Patient();
        BeanUtils.copyProperties(patientDTO, patient);
        return patient;
    }
}

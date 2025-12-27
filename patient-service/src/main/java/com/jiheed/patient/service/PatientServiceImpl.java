package com.jiheed.patient.service;

import com.jiheed.patient.dto.PatientDTO;
import com.jiheed.patient.entities.Patient;
import com.jiheed.patient.mapper.PatientMapper;
import com.jiheed.patient.repository.PatientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PatientServiceImpl implements PatientService {
    private PatientRepository patientRepository;
    private PatientMapper patientMapper;

    @Override
    public PatientDTO savePatient(PatientDTO patientDTO) {
        Patient patient = patientMapper.fromPatientDTO(patientDTO);
        Patient savedPatient = patientRepository.save(patient);
        return patientMapper.fromPatient(savedPatient);
    }

    @Override
    public PatientDTO getPatient(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));
        return patientMapper.fromPatient(patient);
    }

    @Override
    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(patientMapper::fromPatient)
                .collect(Collectors.toList());
    }
}

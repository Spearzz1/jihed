package com.jiheed.doctor.service;

import com.jiheed.doctor.dto.DoctorDTO;
import com.jiheed.doctor.entities.Doctor;
import com.jiheed.doctor.mapper.DoctorMapper;
import com.jiheed.doctor.repository.DoctorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DoctorServiceImpl implements DoctorService {
    private DoctorRepository doctorRepository;
    private DoctorMapper doctorMapper;

    @Override
    public DoctorDTO saveDoctor(DoctorDTO doctorDTO) {
        Doctor doctor = doctorMapper.fromDoctorDTO(doctorDTO);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.fromDoctor(savedDoctor);
    }

    @Override
    public DoctorDTO getDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found"));
        return doctorMapper.fromDoctor(doctor);
    }

    @Override
    public List<DoctorDTO> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(doctorMapper::fromDoctor)
                .collect(Collectors.toList());
    }
}

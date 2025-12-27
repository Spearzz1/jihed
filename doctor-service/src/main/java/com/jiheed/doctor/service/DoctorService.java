package com.jiheed.doctor.service;

import com.jiheed.doctor.dto.DoctorDTO;
import java.util.List;

public interface DoctorService {
    DoctorDTO saveDoctor(DoctorDTO doctorDTO);

    DoctorDTO getDoctor(Long id);

    List<DoctorDTO> getAllDoctors();
}

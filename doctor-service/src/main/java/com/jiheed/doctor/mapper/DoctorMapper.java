package com.jiheed.doctor.mapper;

import com.jiheed.doctor.dto.DoctorDTO;
import com.jiheed.doctor.entities.Doctor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class DoctorMapper {
    public DoctorDTO fromDoctor(Doctor doctor) {
        DoctorDTO doctorDTO = new DoctorDTO();
        BeanUtils.copyProperties(doctor, doctorDTO);
        return doctorDTO;
    }

    public Doctor fromDoctorDTO(DoctorDTO doctorDTO) {
        Doctor doctor = new Doctor();
        BeanUtils.copyProperties(doctorDTO, doctor);
        return doctor;
    }
}

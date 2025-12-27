package com.jiheed.appointment.dto;

import lombok.Data;
import java.util.Date;

@Data
public class AppointmentResponseDTO {
    private Long id;
    private Date date;
    private String status;
    private PatientDTO patient;
    private DoctorDTO doctor;
}

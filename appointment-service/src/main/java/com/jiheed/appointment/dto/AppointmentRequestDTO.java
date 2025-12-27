package com.jiheed.appointment.dto;

import lombok.Data;
import java.util.Date;

@Data
public class AppointmentRequestDTO {
    private Long patientId;
    private Long doctorId;
    private Date date;
    private String status;
}

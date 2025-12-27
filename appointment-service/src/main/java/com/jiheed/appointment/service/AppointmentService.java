package com.jiheed.appointment.service;

import com.jiheed.appointment.dto.AppointmentRequestDTO;
import com.jiheed.appointment.dto.AppointmentResponseDTO;
import java.util.List;

public interface AppointmentService {
    AppointmentResponseDTO saveAppointment(AppointmentRequestDTO appointmentRequestDTO);
    AppointmentResponseDTO getAppointment(Long id);
    List<AppointmentResponseDTO> getAllAppointments();
}

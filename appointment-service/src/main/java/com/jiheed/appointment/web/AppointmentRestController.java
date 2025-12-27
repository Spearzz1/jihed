package com.jiheed.appointment.web;

import com.jiheed.appointment.dto.AppointmentRequestDTO;
import com.jiheed.appointment.dto.AppointmentResponseDTO;
import com.jiheed.appointment.service.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@AllArgsConstructor
public class AppointmentRestController {
    private AppointmentService appointmentService;

    @GetMapping
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    public AppointmentResponseDTO getAppointment(@PathVariable Long id) {
        return appointmentService.getAppointment(id);
    }

    @PostMapping
    public AppointmentResponseDTO saveAppointment(@RequestBody AppointmentRequestDTO appointmentRequestDTO) {
        return appointmentService.saveAppointment(appointmentRequestDTO);
    }
}

package com.jiheed.appointment.service;

import com.jiheed.appointment.clients.DoctorRestClient;
import com.jiheed.appointment.clients.PatientRestClient;
import com.jiheed.appointment.dto.AppointmentRequestDTO;
import com.jiheed.appointment.dto.AppointmentResponseDTO;
import com.jiheed.appointment.dto.DoctorDTO;
import com.jiheed.appointment.dto.PatientDTO;
import com.jiheed.appointment.entities.Appointment;
import com.jiheed.appointment.repository.AppointmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private AppointmentRepository appointmentRepository;
    private PatientRestClient patientRestClient;
    private DoctorRestClient doctorRestClient;

    @Override
    public AppointmentResponseDTO saveAppointment(AppointmentRequestDTO appointmentRequestDTO) {
        // Validation: Verify if patient and doctor exist
        PatientDTO patient = patientRestClient.getPatient(appointmentRequestDTO.getPatientId());
        DoctorDTO doctor = doctorRestClient.getDoctor(appointmentRequestDTO.getDoctorId());

        Appointment appointment = new Appointment();
        appointment.setDate(appointmentRequestDTO.getDate());
        appointment.setStatus(appointmentRequestDTO.getStatus());
        appointment.setPatientId(appointmentRequestDTO.getPatientId());
        appointment.setDoctorId(appointmentRequestDTO.getDoctorId());
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        
        return mapToResponseDTO(savedAppointment, patient, doctor);
    }

    @Override
    public AppointmentResponseDTO getAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
        PatientDTO patient = patientRestClient.getPatient(appointment.getPatientId());
        DoctorDTO doctor = doctorRestClient.getDoctor(appointment.getDoctorId());
        return mapToResponseDTO(appointment, patient, doctor);
    }

    @Override
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream().map(app -> {
            PatientDTO patient = patientRestClient.getPatient(app.getPatientId());
            DoctorDTO doctor = doctorRestClient.getDoctor(app.getDoctorId());
            return mapToResponseDTO(app, patient, doctor);
        }).collect(Collectors.toList());
    }

    private AppointmentResponseDTO mapToResponseDTO(Appointment appointment, PatientDTO patient, DoctorDTO doctor) {
        AppointmentResponseDTO responseDTO = new AppointmentResponseDTO();
        responseDTO.setId(appointment.getId());
        responseDTO.setDate(appointment.getDate());
        responseDTO.setStatus(appointment.getStatus());
        responseDTO.setPatient(patient);
        responseDTO.setDoctor(doctor);
        return responseDTO;
    }
}

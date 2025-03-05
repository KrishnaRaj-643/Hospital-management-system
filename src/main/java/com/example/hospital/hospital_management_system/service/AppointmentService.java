package com.example.hospital.hospital_management_system.service;

import com.example.hospital.hospital_management_system.model.Appointment;
import com.example.hospital.hospital_management_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

   
    public Appointment saveOrUpdateAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);  
    }

    
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

   
    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

   
    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    
    public List<Appointment> getAppointmentsByStatus(String status) {
        return appointmentRepository.findByStatus(status);
    }

    
    public List<Appointment> getAppointmentsByDate(java.util.Date appointmentDate) {
        return appointmentRepository.findByAppointmentDate(appointmentDate);
    }
    
    public List<Appointment> getAppointmentsBySpecialty(String specialty) {
        return appointmentRepository.findBySpecialty(specialty);
    }

    public void saveAppointment(Appointment appointment) {
        appointmentRepository.save(appointment);
    }

    
    public void cancelAppointment(Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        appointment.ifPresent(app -> {
            app.setStatus("Canceled");
            appointmentRepository.save(app);
        });
    }

   
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}

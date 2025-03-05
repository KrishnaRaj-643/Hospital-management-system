package com.example.hospital.hospital_management_system.service;

import com.example.hospital.hospital_management_system.model.Doctor;
import com.example.hospital.hospital_management_system.repository.DoctorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    @Autowired
    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

   
    public Doctor saveOrUpdateDoctor(Doctor doctor) {
        return doctorRepository.save(doctor); 
    }

   
    public List<Doctor> findAllDoctors() {
        return doctorRepository.findAll();
    }

   
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    
    public List<Doctor> getDoctorsByAvailability(boolean available) {
        return doctorRepository.findByAvailable(available);
    }

    
    public boolean deleteDoctor(Long id) {
        if (doctorRepository.existsById(id)) {
            doctorRepository.deleteById(id);
            return true; 
        }
        return false; 
    }
}

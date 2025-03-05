package com.example.hospital.hospital_management_system.controller;

import com.example.hospital.hospital_management_system.model.Doctor;
import com.example.hospital.hospital_management_system.service.DoctorService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/doctors")  
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

   
    @GetMapping
    public String getAllDoctors(Model model) {
        model.addAttribute("doctors", doctorService.findAllDoctors());
        return "doctor/list"; 
    }

   
    @GetMapping("/add")
    public String addDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());  
        return "doctor/add"; 
    }

   
    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctorService.saveOrUpdateDoctor(doctor);  
        return "redirect:/doctors";  
    }

   
    @GetMapping("/edit/{id}")
    public String editDoctorForm(@PathVariable Long id, Model model) {
        Optional<Doctor> optionalDoctor = doctorService.getDoctorById(id);  
        if (optionalDoctor.isPresent()) {
            model.addAttribute("doctor", optionalDoctor.get()); 
            return "doctor/edit";  
        } else {
            return "redirect:/doctors";  
        }
    }

   
    @PostMapping("/edit/{id}")
    public String editDoctor(@PathVariable Long id, @ModelAttribute Doctor doctor) {
        doctor.setId(id); 
        doctorService.saveOrUpdateDoctor(doctor);  
        return "redirect:/doctors"; 
    }

   
    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);  
        return "redirect:/doctors"; 
    }
}

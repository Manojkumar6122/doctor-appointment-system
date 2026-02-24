package com.teks.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.teks.entity.Appointment;
import com.teks.service.AppointmentService;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    
    @GetMapping
    public String viewAppointments(Model model) {
    	List<Appointment> list = appointmentService.getAll(); model.addAttribute("appointments", list); 
    	return "appointments"; 
    	}

    @PostMapping("/save")
    public String saveAppointment(@ModelAttribute Appointment appointment) {

        appointmentService.saveAppointment(appointment);
        return "appointmentsuccess";
    }

    @GetMapping("/cancel")
    public String cancelAppointment(@RequestParam Long id) {

        appointmentService.cancelAppointment(id);
        return "redirect:/appointments";
    }

    @GetMapping("/delete")
    public String deleteAppointment(@RequestParam Long id) {

        appointmentService.deleteAppointment(id);
        return "redirect:/appointments";
    }
}

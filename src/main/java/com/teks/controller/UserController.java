package com.teks.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.teks.entity.Appointment;
import com.teks.entity.User;
import com.teks.service.AppointmentService;
import com.teks.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AppointmentService appointmentService;

   

    // View My Appointments
    @GetMapping("/appointments")
    public String myAppointments(Model model) {

        List<Appointment> list = appointmentService.getAll();
        model.addAttribute("appointments", list);

        return "appointments";
    }
    
   


}

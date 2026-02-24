package com.teks.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @GetMapping
    public String doctorList() {
        return "doctors";
    }

    @GetMapping("/dashboard")
    public String doctorDashboard() {
        return "doctors";
    }
    @GetMapping("/booking")
    public String booking(@RequestParam Long id, Model model) {
        model.addAttribute("doctorId", id);
        return "booking";
    }
}

package com.teks.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.teks.entity.Appointment;
import com.teks.service.AppointmentService;
import com.teks.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

	 @Autowired
	    private AppointmentService appointmentService;

	    @Autowired
	    private UserService userService;

	    @GetMapping("/dashboard")
	    public String dashboard(Model model) {

	        List<Appointment> list = appointmentService.getAll();

	        model.addAttribute("appointments", list);

	        model.addAttribute("totalCount", list.size());
	        model.addAttribute("PendingCount",
	                list.stream().filter(a -> 
	                    a.getStatus() != null &&
	                    a.getStatus().equalsIgnoreCase("Pending")
	                ).count());

	        model.addAttribute("scheduledCount",
	                list.stream().filter(a -> "scheduled".equals(a.getStatus())).count());
	        model.addAttribute("completedCount",
	                list.stream().filter(a -> "completed".equals(a.getStatus())).count());
	        model.addAttribute("rejectedCount",
	                list.stream().filter(a -> "rejected".equals(a.getStatus())).count());
	        model.addAttribute("cancelledCount",
	                list.stream().filter(a -> "cancelled".equals(a.getStatus())).count());

	        return "admin-dashboard";
	    }

	    // Accept
	    @GetMapping("/accept")
	    public String accept(@RequestParam Long id) {
	        appointmentService.updateStatus(id, "scheduled");
	        return "redirect:/admin/dashboard";
	    }

	    // Reject
	    @GetMapping("/reject")
	    public String reject(@RequestParam Long id) {
	        appointmentService.updateStatus(id, "rejected");
	        return "redirect:/admin/dashboard";
	    }

	    // Delete
	    @GetMapping("/delete")
	    public String delete(@RequestParam Long id) {
	        appointmentService.deleteAppointment(id);
	        return "redirect:/admin/dashboard";
	    }

	    // Manage Patients
	    @GetMapping("/patients")
	    public String managePatients(Model model) {
	        model.addAttribute("patients", userService.getAllUsers());
	        return "manage-patients";
	    }

	    // Manage Doctors
	    @GetMapping("/doctors")
	    public String manageDoctors(Model model) {
	        model.addAttribute("doctors", userService.getAllUsers()); // or doctorService
	        return "manage-doctors";
	    }
	    
	    @GetMapping("/update-status")
	    public String updateStatus(@RequestParam Long id,
	                               @RequestParam String status) {

	        appointmentService.updateStatus(id, status.toLowerCase());
	        return "redirect:/admin/dashboard";
	    }

}

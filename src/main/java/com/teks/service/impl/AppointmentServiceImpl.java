package com.teks.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teks.entity.Appointment;
import com.teks.repository.AppointmentRepository;
import com.teks.service.AppointmentService;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    @Override
    public void saveAppointment(Appointment appointment) {
        appointment.setStatus("pending");   // ✅ lowercase
        repo.save(appointment);
    }

    @Override
    public List<Appointment> getAll() {
        return repo.findAll();
    }

    @Override
    public void cancelAppointment(Long id) {
        Appointment apt = repo.findById(id).orElse(null);
        if (apt != null) {
            apt.setStatus("cancelled");   // ✅ lowercase
            repo.save(apt);
        }
    }

    @Override
    public void deleteAppointment(Long id) {
        repo.deleteById(id);
    }

    @Override
    public void updateStatus(Long id, String status) {

        Appointment apt = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        apt.setStatus(status.toLowerCase());  // ✅ VERY IMPORTANT

        repo.save(apt);
    }
    
   

}


   



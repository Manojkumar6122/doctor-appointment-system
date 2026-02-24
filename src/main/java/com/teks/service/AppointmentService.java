package com.teks.service;

import java.util.List;

import com.teks.entity.Appointment;

public interface AppointmentService {

    void saveAppointment(Appointment appointment);
    
    List<Appointment> getAll();
    
    void deleteAppointment(Long id);

    void cancelAppointment(Long id);
    
    void updateStatus(Long id, String status);
    
   


}

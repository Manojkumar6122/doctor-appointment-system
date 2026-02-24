package com.teks.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teks.entity.Patient;
import com.teks.repository.PatientRepository;

@Service
public class PatientService {
    @Autowired 
    private PatientRepository repo;
    
    public List<Patient> getAll() { return repo.findAll(); }
    
    public Patient save(Patient p) { return repo.save(p); }
    
    public Optional<Patient> findById(Long id) { return repo.findById(id); }
    
    public void delete(Long id) { repo.deleteById(id); }
}
package com.teks.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teks.entity.User;
import com.teks.repository.UserRepository;
import com.teks.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Override
    public User addUser(User u) {
        return repo.save(u);
    }

    @Override
    public User updateUser(User u) {
        return repo.save(u);
    }

    @Override
    public void deleteUser(int id) {
        repo.deleteById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @Override
    public User getUserById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public User getUserByEmail(String email) {
        return repo.findByEmail(email);
    }
}

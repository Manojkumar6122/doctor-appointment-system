package com.teks.service;

import java.util.List;

import com.teks.entity.User;

public interface UserService {
	
	

	    User addUser(User u);

	    User updateUser(User u);

	    void deleteUser(int id);

	    List<User> getAllUsers();

	    User getUserById(int id);

	    User getUserByEmail(String email);
	}

	



package com.teks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.teks.entity.User;
import com.teks.service.impl.UserServiceImpl;

@SpringBootApplication
public class VisioncareApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(VisioncareApplication.class, args);
		
		
	}

}

package com.teks.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.teks.DTO.LoginDTO;
import com.teks.entity.User;
import com.teks.service.impl.UserServiceImpl;

@Controller
public class AuthController {

    @Autowired
    private UserServiceImpl service;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user) {
        service.addUser(user);
        return "redirect:/home";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/validate")
    public String validate(@ModelAttribute LoginDTO login, Model model) {

        
        if ("admin@gmail.com".equals(login.getEmail()) 
                && "admin123".equals(login.getPassword())) {

            return "redirect:/admin/dashboard";
        }

       
        User user = service.getUserByEmail(login.getEmail());

        if (user == null) {
            model.addAttribute("message", "User not found!");
            return "login";
        }

        if (user.getPassword().equals(login.getPassword())) {
            return "redirect:/home";
        } else {
            model.addAttribute("message", "Invalid Credentials!");
            return "login";
        }
    }

}

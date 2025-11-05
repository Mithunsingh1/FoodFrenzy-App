package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entities.User;
import com.example.demo.services.UserServices;

@Controller
public class UserController
{
    @Autowired
    private UserServices services;

    // ✅ Show Register Page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("userRegistration", new User());
        return "register";  // loads register.html
    }

    // ✅ Save Registered User
    @PostMapping("/register")
    public String addUser(@ModelAttribute("userRegistration") User user, Model model) {

        this.services.addUser(user);  // saving user
        System.out.println("User Registered: " + user);

        model.addAttribute("success", "User Registered Successfully!");

        return "redirect:/login"; // after register go to login
    }

    @GetMapping("/updatingUser/{id}")
    public String updateUser(@ModelAttribute User user, @PathVariable("id") int id) {
        this.services.updateUser(user, id);
        return "redirect:/admin/services";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable("id") int id) {
        this.services.deleteUser(id);
        return "redirect:/admin/services";
    }
}

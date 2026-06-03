package com.referralconnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.referralconnect.entity.User;
import com.referralconnect.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/register")
    public String saveUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
        Model model) {

        User existingUser = userRepository.findByEmail(email);

        if (existingUser != null) {

    model.addAttribute(
            "error",
            "Email already exists!");

    return "register";
}

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("USER");

        userRepository.save(user);

        System.out.println("User Registered Successfully");

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        User user = userRepository.findByEmail(email);

        if (user != null &&
        user.getPassword().equals(password)) {

    session.setAttribute("userEmail", email);

    if (user.getRole().equals("ADMIN")) {
        return "redirect:/admin/dashboard";
    }

    return "redirect:/dashboard";
}

        model.addAttribute("error", "Invalid Email or Password");

        return "login";
    }
}
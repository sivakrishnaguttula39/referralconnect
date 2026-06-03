package com.referralconnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.referralconnect.repository.CompanyRepository;
import com.referralconnect.repository.UserRepository;

@Controller
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {

        long totalUsers = userRepository.count();
        long totalCompanies = companyRepository.count();

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalCompanies", totalCompanies);

        return "admin-dashboard";
    }
}
package com.referralconnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.referralconnect.repository.ApplicationRepository;
import com.referralconnect.repository.CompanyRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        String userEmail =
                (String) session.getAttribute("userEmail");

        long applicationCount = 0;

        if (userEmail != null) {
            applicationCount =
                    applicationRepository.countByUserEmail(userEmail);
        }

        long companyCount = companyRepository.count();

        model.addAttribute("applicationCount",
                applicationCount);

        model.addAttribute("companyCount",
                companyCount);

        return "dashboard";
    }
}
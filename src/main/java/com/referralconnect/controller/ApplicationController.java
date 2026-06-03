package com.referralconnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.referralconnect.entity.Application;
import com.referralconnect.repository.ApplicationRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @PostMapping("/apply")
public String apply(
        @RequestParam String companyName,
        HttpSession session) {

    String userEmail =
            (String) session.getAttribute("userEmail");

    System.out.println("=================================");
    System.out.println("EMAIL FROM SESSION = " + userEmail);
    System.out.println("COMPANY = " + companyName);
    System.out.println("=================================");

    Application application = new Application();

    application.setUserEmail(userEmail);
    application.setCompanyName(companyName);

    applicationRepository.save(application);

    return "redirect:/companies";
}
}
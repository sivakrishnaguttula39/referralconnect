package com.referralconnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.referralconnect.entity.Company;
import com.referralconnect.repository.CompanyRepository;

@Controller
public class CompanyController {

    @Autowired
    private CompanyRepository companyRepository;

    @GetMapping("/admin/add-company")
    public String addCompanyPage() {
        return "add-company";
    }

    @PostMapping("/admin/add-company")
    public String saveCompany(
            @RequestParam String companyName,
            @RequestParam String jobRole,
            @RequestParam String experience,
            @RequestParam String applyLink) {

        Company company = new Company();

        company.setCompanyName(companyName);
        company.setJobRole(jobRole);
        company.setExperience(experience);
        company.setApplyLink(applyLink);

        companyRepository.save(company);

        return "redirect:/admin/add-company";
    }
    @GetMapping("/companies")
    public String viewCompanies(Model model) {

        model.addAttribute(
                "companies",
                companyRepository.findAll());

        return "companies";
    }
}
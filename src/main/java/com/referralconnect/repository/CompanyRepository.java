package com.referralconnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.referralconnect.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

}
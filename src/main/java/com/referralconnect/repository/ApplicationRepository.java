package com.referralconnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.referralconnect.entity.Application;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {

    long countByUserEmail(String userEmail);

}
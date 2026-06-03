package com.referralconnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.referralconnect.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}

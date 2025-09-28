package com.mamta.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mamta.entity.UserLogin;

public interface UserRepository extends JpaRepository<UserLogin, Long> {

}

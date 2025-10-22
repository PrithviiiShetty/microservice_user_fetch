package com.prithvi.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prithvi.model.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}

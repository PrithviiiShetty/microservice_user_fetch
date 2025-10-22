package com.prithvi.service.impl;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prithvi.model.User;
import com.prithvi.repo.UserRepo;
import com.prithvi.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepo userDAO;

	@Override
	public ResponseEntity<Map<String, Object>> getUserById(int id) {
		try {
			Optional<User> userDetails = userDAO.findById(id);

			if (userDetails.isPresent()) {
				return ResponseEntity.status(HttpStatus.OK).body(Map.of("Status", "Success", "User", userDetails.get()));
			} else {
				return ResponseEntity.status(HttpStatus.OK).body(Map.of("Status", "Fail", "Message", "User Not Found"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("Status", "Error", "Message", "Technical error occurred", "Details", e.getMessage()));
		}
	}

}

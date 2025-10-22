package com.prithvi.contoller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prithvi.model.User;
import com.prithvi.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;

	@GetMapping(value = "/fetch/{id}")
	public ResponseEntity<Map<String, Object>> fetchUser(@PathVariable int id) {
		System.out.println("Inside Controller, Fetch");
		return userService.getUserById(id);
	}

}

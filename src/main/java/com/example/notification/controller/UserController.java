package com.example.notification.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.notification.entity.User;
import com.example.notification.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService service;

	@PostMapping
	public User create(@RequestBody User user) {
		return service.createUser(user);
	}

	@GetMapping
	public List<User> list() {
		return service.getAllUsers();
	}

	@GetMapping("/{id}")
	public User get(@PathVariable Long id) {
		return service.getUser(id);
	}
}
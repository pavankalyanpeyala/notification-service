package com.example.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.notification.dto.NotificationRequest;
import com.example.notification.entity.NotificationHistory;
import com.example.notification.repository.NotificationRepository;
import com.example.notification.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

	@Autowired
	private NotificationService service;

	@Autowired
	private NotificationRepository repository;

	@PostMapping("/send")
	public NotificationHistory send(@RequestBody NotificationRequest request) {
		return service.sendNotification(request);
	}

	@GetMapping("/user/{userId}")
	public List<NotificationHistory> byUser(@PathVariable Long userId) {
		return repository.findByUserId(userId);
	}

	@GetMapping("/status/{status}")
	public List<NotificationHistory> byStatus(@PathVariable String status) {
		return repository.findByStatus(status);
	}

	@GetMapping("/type/{type}")
	public List<NotificationHistory> byType(@PathVariable String type) {
		return repository.findByType(type);
	}
}
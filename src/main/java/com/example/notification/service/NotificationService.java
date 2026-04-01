package com.example.notification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

import com.example.notification.dto.NotificationRequest;
import com.example.notification.entity.NotificationHistory;
import com.example.notification.entity.NotificationPreference;
import com.example.notification.repository.NotificationRepository;
import com.example.notification.repository.PreferenceRepository;

@Service
public class NotificationService {

	@Autowired
	private NotificationRepository historyRepo;

	@Autowired
	private PreferenceRepository prefRepo;

	public NotificationHistory sendNotification(NotificationRequest request) {

		NotificationPreference pref = prefRepo.findByUserId(request.getUserId()).orElseThrow();

		boolean enabled = false;

		switch (request.getType()) {
		case "EMAIL":
			enabled = pref.isEmailEnabled();
			break;
		case "SMS":
			enabled = pref.isSmsEnabled();
			break;
		case "PUSH":
			enabled = pref.isPushEnabled();
			break;
		}

		NotificationHistory history = new NotificationHistory();
		history.setUserId(request.getUserId());
		history.setType(request.getType());
		history.setMessage(request.getMessage());
		history.setCreatedAt(LocalDateTime.now());

		history.setStatus(enabled ? "SENT" : "FAILED");

		return historyRepo.save(history);
	}
}
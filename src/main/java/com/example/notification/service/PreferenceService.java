package com.example.notification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.notification.entity.NotificationPreference;
import com.example.notification.repository.PreferenceRepository;

@Service
public class PreferenceService {

	@Autowired
	private PreferenceRepository repository;

	public NotificationPreference updatePreferences(Long userId, NotificationPreference pref) {

		NotificationPreference existing = repository.findByUserId(userId).orElseThrow();

		existing.setEmailEnabled(pref.isEmailEnabled());
		existing.setSmsEnabled(pref.isSmsEnabled());
		existing.setPushEnabled(pref.isPushEnabled());

		return repository.save(existing);
	}

	public NotificationPreference getPreferences(Long userId) {
		return repository.findByUserId(userId).orElseThrow();
	}
}

package com.example.notification.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.notification.entity.User;
import com.example.notification.entity.NotificationPreference;
import com.example.notification.repository.UserRepository;
import com.example.notification.repository.PreferenceRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PreferenceRepository preferenceRepository;

	public User createUser(User user) {
		User saved = userRepository.save(user);

		NotificationPreference pref = new NotificationPreference();
		pref.setUserId(saved.getId());
		pref.setEmailEnabled(false);
		pref.setSmsEnabled(false);
		pref.setPushEnabled(false);

		preferenceRepository.save(pref);

		return saved;
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public User getUser(Long id) {
		return userRepository.findById(id).orElseThrow();
	}
}
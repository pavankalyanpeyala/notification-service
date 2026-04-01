package com.example.notification.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.notification.entity.NotificationPreference;

public interface PreferenceRepository extends JpaRepository<NotificationPreference, Long> {
	Optional<NotificationPreference> findByUserId(Long userId);
}
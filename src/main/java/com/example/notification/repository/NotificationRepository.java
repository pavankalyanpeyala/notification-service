package com.example.notification.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.notification.entity.NotificationHistory;

public interface NotificationRepository extends JpaRepository<NotificationHistory, Long> {
	List<NotificationHistory> findByUserId(Long userId);

	List<NotificationHistory> findByStatus(String status);

	List<NotificationHistory> findByType(String type);
}
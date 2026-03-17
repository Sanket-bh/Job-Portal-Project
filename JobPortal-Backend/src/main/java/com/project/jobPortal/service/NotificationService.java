package com.project.jobPortal.service;

import com.project.jobPortal.entity.Notification;
import com.project.jobPortal.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Object getUserNotifications(String email) {
        return notificationRepository.findByEmail(email);
    }

    public void notify(String email, String message) {
        Notification notification = Notification.builder()
                .email(email)
                .message(message)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);
    }

}

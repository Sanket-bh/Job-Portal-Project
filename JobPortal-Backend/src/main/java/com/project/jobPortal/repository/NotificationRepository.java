package com.project.jobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.jobPortal.entity.Notification;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByEmail(String email);
}


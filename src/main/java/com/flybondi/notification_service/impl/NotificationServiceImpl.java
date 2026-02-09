package com.flybondi.notification_service.impl;

import com.flybondi.notification_service.entity.Notification;
import com.flybondi.notification_service.repository.NotificationRepository;
import com.flybondi.notification_service.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;

    public NotificationServiceImpl(NotificationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Notification send(Notification notification) {
        return repository.save(notification);
    }
}

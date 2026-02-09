package com.flybondi.notification_service.service;

import com.flybondi.notification_service.entity.Notification;

public interface NotificationService {
    Notification send(Notification notification);
}

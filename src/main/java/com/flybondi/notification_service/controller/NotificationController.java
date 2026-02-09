package com.flybondi.notification_service.controller;

import com.flybondi.notification_service.entity.Notification;
import com.flybondi.notification_service.service.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public Notification send(@RequestBody Notification notification) {
        return service.send(notification);
    }
}

package com.flybondi.notification_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class NotificationRequest {
    private Long userId;
    private Long bookingId;
    private String type;
    private String message;
}

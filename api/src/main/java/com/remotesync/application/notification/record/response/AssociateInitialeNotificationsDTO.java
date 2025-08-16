package com.remotesync.application.notification.record.response;

public record AssociateInitialeNotificationsDTO(
        PagedNotificationDTO notifications,
        Long urgentCount ,
        Long importantCount ,
        Long normalCount
) {
}

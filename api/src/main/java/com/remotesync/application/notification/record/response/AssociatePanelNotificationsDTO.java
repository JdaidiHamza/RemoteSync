package com.remotesync.application.notification.record.response;

public record AssociatePanelNotificationsDTO(
        PagedNotificationDTO notifications,
        Long countUnreadNotifications
) {
}

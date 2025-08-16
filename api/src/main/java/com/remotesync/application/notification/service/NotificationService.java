package com.remotesync.application.notification.service;

import com.remotesync.application.notification.record.request.NotificationByStatusDTO;
import com.remotesync.application.notification.record.request.PagedNotificationSearchDTO;
import com.remotesync.application.notification.record.response.PagedNotificationDTO;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface NotificationService {
    PagedNotificationDTO getAssociateNotifications(PagedNotificationSearchDTO pagedNotificationSearchDTO);
    Long countTotalAssociateNotificationsByStatus(NotificationByStatusDTO notificationByStatusDTO);
    Long countUnreadNotifications(UUID userId);
    void setNotificationAsRead(String notificationId);
    void markAllNotificationAsRead(UUID userId);


}

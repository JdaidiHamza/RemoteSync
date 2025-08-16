package com.remotesync.application.notification.mapper;

import com.remotesync.application.notification.record.response.NotificationDTO;
import com.remotesync.domain.notification.model.Notification;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    NotificationDTO toNotificationDTO(Notification notification);
}

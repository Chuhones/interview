package ru.interview.filter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class NotificationFilter {

    UserSettingsService userSettingsService;
    NotificationHistoryService notificationHistoryService;

    public List<Notification> filter(String senderId, List<Notification> msgs) {
        //TODO проверить корректность входных данных
        var dateFrom = Instant.now();
        var receiverIds = msgs.stream()
                .map(Notification::getReceiverId)
                .distinct()
                .toList();
        var messageIds = msgs.stream()
                .map(Notification::getId)
                .distinct()
                .toList();

        List<Notification> uniqMessages = new ArrayList<>();
        for(Notification message :msgs) {
            var isNonUniq = uniqMessages.stream().anyMatch( msg -> msg.getId().equals(message.getId())
                    && msg.getReceiverId().equals(message.getReceiverId()));

            if(!isNonUniq) {
                uniqMessages.add(message);
            }
        }



        var receiverSettings = userSettingsService.getReceiverSettings(receiverIds);
        var msgHistoryList = notificationHistoryService.getNotificationHistoryByMessageIdAndReceiverId(messageIds, receiverIds, dateFrom);
        //TODO протестировать вариант с MAP

        List<Notification> filtered = new ArrayList<>();
        for (Notification notification : uniqMessages) {

            var setting = receiverSettings.get(notification.getReceiverId());

            var dublicate = msgHistoryList.stream()
                    .anyMatch(history -> history.getId().equals(notification.getId())
                                        && history.getReceiverId().equals(notification.getReceiverId()));

            if (!dublicate
                    && (setting == null
                        || (!setting.getBlockedSenderIds().contains(senderId)
                            && setting.getAllowedChannels().contains(notification.getNotificationType())))) {
                filtered.add(notification);
            }
        }

        return filtered;
    }

}



package ru.interview.filter;

import java.time.Instant;
import java.util.List;

public interface NotificationHistoryService {

    public List<Notification> getNotificationHistoryByMessageIdAndReceiverId(List<String> messageId,
                                                                             List<String> receiverId,
                                                                             Instant dateFrom);

}

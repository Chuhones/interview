package ru.interview.filter;

import java.util.List;
import java.util.Set;

public class ReceiverConfig {

    private List<NotificationType> allowedChannels;
    private Set<String> blockedSenderIds;

    public List<NotificationType> getAllowedChannels() {
        return allowedChannels;
    }

    public void setAllowedChannels(List<NotificationType> allowedChannels) {
        this.allowedChannels = allowedChannels;
    }

    public Set<String> getBlockedSenderIds() {
        return blockedSenderIds;
    }

    public void setBlockedSenderIds(Set<String> blockedSenderIds) {
        this.blockedSenderIds = blockedSenderIds;
    }
}


package ru.interview.filter;

import java.util.List;
import java.util.Map;

public interface UserSettingsService {

    public Map<String, ReceiverConfig> getReceiverSettings(List<String> receiverIds);

}

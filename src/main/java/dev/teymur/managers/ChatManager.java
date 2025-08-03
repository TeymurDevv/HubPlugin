package dev.teymur.managers;

import java.util.HashSet;
import java.util.UUID;

public class ChatManager {
    private final HashSet<UUID> chatToggledOff = new HashSet<>();
    private boolean globallyMuted = false;

    public boolean isChatToggled(UUID uuid) {
        return chatToggledOff.contains(uuid);
    }

    public void toggleChat(UUID uuid) {
        if (chatToggledOff.contains(uuid)) {
            chatToggledOff.remove(uuid);
        } else {
            chatToggledOff.add(uuid);
        }
    }

    public boolean isGloballyMuted() {
        return globallyMuted;
    }

    public void setGloballyMuted(boolean muted) {
        this.globallyMuted = muted;
    }
}

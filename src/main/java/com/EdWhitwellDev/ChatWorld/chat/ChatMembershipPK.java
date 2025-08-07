package com.EdWhitwellDev.ChatWorld.chat;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ChatMembershipPK implements Serializable {
    private Long userId;
    private Long chatId;

    public ChatMembershipPK() {}

    public ChatMembershipPK(Long userId, Long chatId) {
        this.userId = userId;
        this.chatId = chatId;
    }

    // equals and hashCode are mandatory for composite keys
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ChatMembershipPK that)) return false;
        return Objects.equals(userId, that.userId) && Objects.equals(chatId, that.chatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, chatId);
    }
}

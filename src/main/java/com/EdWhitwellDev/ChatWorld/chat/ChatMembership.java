package com.EdWhitwellDev.ChatWorld.chat;

import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import jakarta.persistence.*;

@Entity
public class ChatMembership {

    @EmbeddedId
    private ChatMembershipPK id;
    @ManyToOne
    @MapsId("userId") // maps the embedded key
    @JoinColumn(name = "user_id")
    private UserCustom user;

    @ManyToOne
    @MapsId("chatId")
    @JoinColumn(name = "chat_id")
    private Chat chat;

    private String role;

    public ChatMembership() {
    }
    public ChatMembership(UserCustom user, Chat chat, String role) {
        this.id = new ChatMembershipPK(user.getId(), chat.getId());
        this.user = user;
        this.chat = chat;
        this.role = role;
    }

    public ChatMembershipPK getId() {
        return id;
    }
    public void setId(ChatMembershipPK id) {
        this.id = id;
    }
    public UserCustom getUser() {
        return user;
    }
    public void setUser(UserCustom user) {
        this.user = user;
    }
    public Chat getChat() {
        return chat;
    }
    public void setChat(Chat chat) {
        this.chat = chat;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}

package com.EdWhitwellDev.ChatWorld.chat;
import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @ManyToOne
    @JoinColumn(name = "chat_id", nullable = false)
    private Chat chat;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserCustom user;

    public Message() {
    }
    public Message(Long id, String content, Chat chat, UserCustom user) {
        this.id = id;
        this.content = content;
        this.chat = chat;
        this.user = user;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public Chat getChat() {
        return chat;
    }
    public void setChat(Chat chat) {
        this.chat = chat;
    }
    public UserCustom getUser() {
        return user;
    }
    public void setUser(UserCustom user) {
        this.user = user;
    }


}

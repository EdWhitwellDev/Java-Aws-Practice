package com.EdWhitwellDev.ChatWorld.chat;

public class MessageDTO {

    private String content;
    private String username;

    public MessageDTO() {
    }

    public MessageDTO(String content, String username) {
        this.content = content;
        this.username = username;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

}

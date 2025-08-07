package com.EdWhitwellDev.ChatWorld.chat;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class ChatDTO {
    @NotBlank(message = "Chat name cannot be blank")
    private String name;
    private Long Id;

    public ChatDTO() {
    }

    public ChatDTO(@NotBlank(message = "Chat name cannot be blank") String name, Long id) {
        this.name = name;
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
    }

}

package com.EdWhitwellDev.ChatWorld.chat.mapper;

import com.EdWhitwellDev.ChatWorld.chat.*;
import com.EdWhitwellDev.ChatWorld.chat.bodies.CreateChatRequest;

public class ChatMapper {
    public static Chat toEntity(ChatDTO dto) {
        Chat chat = new Chat();
        chat.setName(dto.getName());
        return chat;
    }
    public static Chat toEntity(CreateChatRequest dto) {
        Chat chat = new Chat();
        chat.setName(dto.name());
        return chat;
    }

    public static ChatDTO toDTO(Chat entity) {
        ChatDTO chatDTO = new ChatDTO();
        chatDTO.setName(entity.getName());
        chatDTO.setId(entity.getId());
        return chatDTO;
    }
}

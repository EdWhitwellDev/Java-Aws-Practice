package com.EdWhitwellDev.ChatWorld.chat.mapper;

import com.EdWhitwellDev.ChatWorld.chat.Message;
import com.EdWhitwellDev.ChatWorld.chat.MessageDTO;
public class MessageMapper {
    public static Message toEntity(MessageDTO dto) {
        Message message = new Message();
        message.setContent(dto.getContent());
        return message;
    }

    public static MessageDTO toDTO(Message entity) {
        return new MessageDTO(entity.getContent(), entity.getUser().getUsername());
    }
}

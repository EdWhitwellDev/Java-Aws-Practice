package com.EdWhitwellDev.ChatWorld.chat.bodies;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateChatRequest(
        @NotBlank(message = "Name cannot be blank")
        String name) {

}
package com.EdWhitwellDev.ChatWorld.chat.bodies;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MessageRequest(
        @NotBlank(message = "message cannot be blank")
        String content) {

}

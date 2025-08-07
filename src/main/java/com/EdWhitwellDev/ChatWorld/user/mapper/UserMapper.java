package com.EdWhitwellDev.ChatWorld.user.mapper;
import com.EdWhitwellDev.ChatWorld.auth.SignupRequest;
import com.EdWhitwellDev.ChatWorld.user.*;

public class UserMapper {
    public static UserCustom toEntity(UserDTO dto) {
        return new UserCustom(dto.getUsername(), dto.getEmail());
    }

    public static UserCustom toEntity(SignupRequest dto) {
        return new UserCustom(dto.name(), dto.email());
    }

    public static UserDTO toDTO(UserCustom entity) {
        return new UserDTO(entity.getUsername(), entity.getEmail());
    }
}

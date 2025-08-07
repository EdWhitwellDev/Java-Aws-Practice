package com.EdWhitwellDev.ChatWorld.chat;

import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMembershipRepository extends JpaRepository<ChatMembership, ChatMembershipPK> {
    List<ChatMembership> findByUser(UserCustom user);
    List<ChatMembership> findByChat(Chat group);

}


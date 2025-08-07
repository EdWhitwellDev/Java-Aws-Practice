package com.EdWhitwellDev.ChatWorld;

import com.EdWhitwellDev.ChatWorld.chat.Chat;
import com.EdWhitwellDev.ChatWorld.chat.ChatMembership;
import com.EdWhitwellDev.ChatWorld.chat.ChatMembershipRepository;
import com.EdWhitwellDev.ChatWorld.chat.ChatRepository;
import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import com.EdWhitwellDev.ChatWorld.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ChatMembershipRepository chatMembershipRepository;
    private final ChatRepository chatRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository,
                      PasswordEncoder passwordEncoder,
                      ChatMembershipRepository chatMembershipRepository,
                      ChatRepository chatRepository) {
        this.userRepository = userRepository;
        this.chatMembershipRepository = chatMembershipRepository;
        this.passwordEncoder = passwordEncoder;
        this.chatRepository = chatRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            UserCustom user1 = new UserCustom();
            user1.setUsername("test_user_1");
            user1.setEmail("test_1@test.com");
            user1.setHashedPassword(passwordEncoder.encode("password1"));

            UserCustom user2 = new UserCustom();
            user2.setUsername("test_user_2");
            user2.setEmail("test_2@test.com");
            user2.setHashedPassword(passwordEncoder.encode("password2"));

            userRepository.saveAll(List.of(user1, user2));

            Chat chat1 = new Chat();
            chat1.setName("Test Chat");

            chatRepository.save(chat1);

            // Create memberships for the users in the chat
            chatMembershipRepository.saveAll(List.of(
                new ChatMembership(user1, chat1, "OWNER"),
                new ChatMembership(user2, chat1, "MEMBER")
            ));
        }




    }
}

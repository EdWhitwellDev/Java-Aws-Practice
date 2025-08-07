package com.EdWhitwellDev.ChatWorld.chat;

import com.EdWhitwellDev.ChatWorld.chat.bodies.CreateChatRequest;
import com.EdWhitwellDev.ChatWorld.chat.bodies.MessageRequest;
import com.EdWhitwellDev.ChatWorld.chat.mapper.ChatMapper;
import com.EdWhitwellDev.ChatWorld.chat.mapper.MessageMapper;
import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import com.EdWhitwellDev.ChatWorld.user.UserDTO;
import com.EdWhitwellDev.ChatWorld.user.UserRepository;
import com.EdWhitwellDev.ChatWorld.user.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {
    private final ChatRepository repo;
    private final UserRepository userRepository;
    private final ChatMembershipRepository chatMembershipRepository;

    public ChatService(ChatRepository repo, UserRepository userRepository,
                       ChatMembershipRepository chatMembershipRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
        this.chatMembershipRepository = chatMembershipRepository;
    }

    public ChatDTO createChat(CreateChatRequest dto, String email) {
        // find the user by email
        UserCustom creator = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Chat saved = repo.save(ChatMapper.toEntity(dto));

        // Create a new ChatMembership for the creator
        ChatMembership membership = new ChatMembership(creator, saved, "OWNER");
        chatMembershipRepository.save(membership);

        return ChatMapper.toDTO(saved);
    }

    public void addMember(String requestEmail, Long chatId, String email) {
        UserCustom requester = userRepository.findByEmail(requestEmail)
                .orElseThrow(() -> new IllegalArgumentException("Requester not found"));

        Chat chat = repo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("Chat not found"));
        // Check if the requester is a member of the chat
        ChatMembershipPK pk = new ChatMembershipPK(requester.getId(), chat.getId());
        ChatMembership requesterMembership = chatMembershipRepository.findById(pk)
                .orElseThrow(() -> new IllegalArgumentException("Requester is not a member of the chat"));

        if (!requesterMembership.getRole().equals("OWNER") &&
            !requesterMembership.getRole().equals("ADMIN")) {
            throw new IllegalArgumentException("Only owners or admins can add members");
        }

        UserCustom newMember = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("New member not found"));

        // Check if the new member is already in the chat
        ChatMembershipPK existingMembershipPK = new ChatMembershipPK(newMember.getId(), chat.getId());
        if (chatMembershipRepository.existsById(existingMembershipPK)) {
            throw new IllegalArgumentException("User is already a member of the chat");
        }


        // Create a new ChatMembership for the new member
        ChatMembership membership = new ChatMembership(newMember, chat, "MEMBER");
        chatMembershipRepository.save(membership);
    }

    public MessageDTO sendMessage(String userEmail, Long chatId, MessageRequest dto) {
        UserCustom user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Chat chat = repo.findById(chatId)
                .orElseThrow(() -> new IllegalArgumentException("Chat not found"));
        // Check if the user is a member of the chat
        ChatMembershipPK pk = new ChatMembershipPK(user.getId(), chatId);
        if (!chatMembershipRepository.existsById(pk)) {
            throw new IllegalArgumentException("User is not a member of the chat");
        }

        Message message = new Message();
        message.setContent(dto.content());
        message.setChat(chat);
        message.setUser(user);

        chat.getMessages().add(message);
        repo.save(chat);

        return MessageMapper.toDTO(message);
    }

    public List<ChatDTO> getAllChats() {
        return repo.findAll()
                .stream()
                .map(ChatMapper::toDTO)
                .collect(Collectors.toList());
    }
    public List<UserDTO> getChatMembers(Long id) {
        Chat chat = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chat not found"));

        List<ChatMembership> memberships = chatMembershipRepository.findByChat(chat);
        return memberships.stream()
                .map(membership -> UserMapper.toDTO(membership.getUser()))
                .collect(Collectors.toList());
    }

    public List<ChatDTO> getUserChats(String userEmail) {
        UserCustom user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        List<ChatMembership> memberships = chatMembershipRepository.findByUser(user);
        return memberships.stream()
                .map(membership -> ChatMapper.toDTO(membership.getChat()))
                .collect(Collectors.toList());

    }
    public List<MessageDTO> getChatMessages(String userEmail, Long id) {
        UserCustom user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Chat chat = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chat not found"));
        // Check if the user is a member of the chat
        ChatMembershipPK pk = new ChatMembershipPK(user.getId(), id);
        if (!chatMembershipRepository.existsById(pk)) {
            throw new IllegalArgumentException("User is not a member of the chat");
        }
        // Fetch the chat messages

        List<Message> messages = chat.getMessages();
        return messages.stream()
                .map(MessageMapper::toDTO)
                .collect(Collectors.toList());
    }
}

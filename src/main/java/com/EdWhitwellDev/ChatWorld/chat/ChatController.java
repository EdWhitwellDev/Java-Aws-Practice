package com.EdWhitwellDev.ChatWorld.chat;
import com.EdWhitwellDev.ChatWorld.chat.bodies.CreateChatRequest;
import com.EdWhitwellDev.ChatWorld.chat.bodies.MessageRequest;
import com.EdWhitwellDev.ChatWorld.user.UserCustom;
import com.EdWhitwellDev.ChatWorld.user.UserDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
public class ChatController {
    final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    @PostMapping("/create_new_chat")
    public ResponseEntity<ChatDTO> createChat(@AuthenticationPrincipal UserDetails user,
                                              @RequestBody @Valid CreateChatRequest request) {
        System.out.println("Creating chat for user: " + user.getUsername());
        return ResponseEntity.ok(service.createChat(request, user.getUsername()));
    }

    @PostMapping("/add_member")
    public ResponseEntity<Void> addMember(@AuthenticationPrincipal UserDetails user,
                                          @RequestParam Long chatId,
                                          @RequestParam String email) {
        service.addMember(user.getUsername(), chatId, email);
        return ResponseEntity.ok().build();
    }

    @PostMapping("chat/{id}/send_message")
    public ResponseEntity<MessageDTO> sendMessage(@AuthenticationPrincipal UserDetails user,
                                                  @PathVariable Long id,
                                                  @RequestBody @Valid MessageRequest messageRequest) {
        System.out.println("Sending message in chat ID: " + id + " for user: " + user.getUsername());
        return ResponseEntity.ok(service.sendMessage(user.getUsername(), id, messageRequest));
    }

    @GetMapping("/my_chats")
    public ResponseEntity<List<ChatDTO>> getMyChats(@AuthenticationPrincipal UserDetails user) {
        System.out.println("Fetching chats for user: " + user);
        List<ChatDTO> chats = service.getUserChats(user.getUsername());
        return ResponseEntity.ok(chats);
    }

    @GetMapping("/chat/{id}/messages")
    public ResponseEntity<List<MessageDTO>> getChatMessages(@AuthenticationPrincipal UserDetails user, @PathVariable Long id) {
        List<MessageDTO> messages = service.getChatMessages(user.getUsername(), id);
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/chat/{id}/members")
    public ResponseEntity<List<UserDTO>> getChatMembers(@PathVariable Long id) {
        List<UserDTO> members = service.getChatMembers(id);
        return ResponseEntity.ok(members);

    }
}

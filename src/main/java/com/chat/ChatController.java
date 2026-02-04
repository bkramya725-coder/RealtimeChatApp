package com.chat;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Room chat
    @MessageMapping("/room.send")
    public void sendToRoom(ChatMessage message) {
        message.setType(ChatMessage.MessageType.CHAT);
    
        messagingTemplate.convertAndSend(
            "/topic/room/" + message.getRoom(),
            message
        );
    }

    // Private chat
    @MessageMapping("/private.send")
    public void sendPrivate(ChatMessage message) {
        message.setType(ChatMessage.MessageType.PRIVATE);
        messagingTemplate.convertAndSendToUser(
                message.getReceiver(),
                "/queue/private",
                message
        );
    }
}
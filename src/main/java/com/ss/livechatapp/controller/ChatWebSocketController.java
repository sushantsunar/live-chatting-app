package com.ss.livechatapp.controller;

import com.ss.livechatapp.dto.ChatMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Controller
public class ChatWebSocketController {

    private static final Logger log = LoggerFactory.getLogger(ChatWebSocketController.class);

    private final SimpMessagingTemplate messagingTemplate;
    private final Map<String, Set<String>> roomParticipants = new ConcurrentHashMap<>();

    @Autowired
    public ChatWebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.send/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public ChatMessage sendMessage(@DestinationVariable String roomId,
                                   ChatMessage chatMessage) {
        chatMessage.setTimestamp(LocalDateTime.now().toString());
        chatMessage.setRoomId(roomId);
        log.info("Message sent in room {}: {}", roomId, chatMessage.getContent());
        return chatMessage;
    }

    @MessageMapping("/chat.join/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public ChatMessage joinRoom(@DestinationVariable String roomId,
                                @Payload ChatMessage chatMessage,
                                SimpMessageHeaderAccessor headerAccessor) {
        // Add username and roomId to WebSocket session
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
        headerAccessor.getSessionAttributes().put("roomId", roomId);

        // Track participants
        roomParticipants.computeIfAbsent(roomId, k -> ConcurrentHashMap.newKeySet())
                .add(chatMessage.getSender());

        chatMessage.setType(ChatMessage.MessageType.JOIN);
        chatMessage.setTimestamp(LocalDateTime.now().toString());
        chatMessage.setContent(chatMessage.getSender() + " joined the room!");

        // Send updated participant list
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/participants",
                roomParticipants.get(roomId));

        log.info("{} joined room {}", chatMessage.getSender(), roomId);

        return chatMessage;
    }

    @MessageMapping("/chat.leave/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public ChatMessage leaveRoom(@DestinationVariable String roomId,
                                 @Payload ChatMessage chatMessage) {
        roomParticipants.getOrDefault(roomId, new HashSet<>())
                .remove(chatMessage.getSender());

        chatMessage.setType(ChatMessage.MessageType.LEAVE);
        chatMessage.setTimestamp(LocalDateTime.now().toString());
        chatMessage.setContent(chatMessage.getSender() + " left the room!");

        // Send updated participant list
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/participants",
                roomParticipants.get(roomId));

        log.info("{} left room {}", chatMessage.getSender(), roomId);

        return chatMessage;
    }

    @MessageMapping("/chat.typing/{roomId}")
    public void typing(@DestinationVariable String roomId,
                       @Payload Map<String, String> payload) {
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/typing", payload);
        log.info("Typing indicator in room {}: {}", roomId, payload);
    }
}

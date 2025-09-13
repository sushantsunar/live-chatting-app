package com.ss.livechatapp.controller;

import com.ss.livechatapp.dto.ChatRoom;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatRestController {

    private static final Logger log = LoggerFactory.getLogger(ChatRestController.class);

    private final Map<String, ChatRoom> chatRooms = new ConcurrentHashMap<>();

    @PostMapping("/rooms")
    public ResponseEntity<ChatRoom> createRoom(@RequestBody @Valid ChatRoom room) {
        String roomId = UUID.randomUUID().toString();
        room.setRoomId(roomId);
        chatRooms.put(roomId, room);
        log.info("Room created: {}", room.getRoomName());
        return ResponseEntity.ok(room);
    }

    @GetMapping("/rooms")
    public ResponseEntity<List<ChatRoom>> getAllRooms() {
        return ResponseEntity.ok(new ArrayList<>(chatRooms.values()));
    }

    @GetMapping("/rooms/{roomId}")
    public ResponseEntity<ChatRoom> getRoom(@PathVariable String roomId) {
        ChatRoom room = chatRooms.get(roomId);
        if (room == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(room);
    }

    @DeleteMapping("/rooms/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable String roomId) {
        chatRooms.remove(roomId);
        log.info("Room deleted: {}", roomId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/rooms/{roomId}/participants")
    public ResponseEntity<Set<String>> getRoomParticipants(@PathVariable String roomId) {
        ChatRoom room = chatRooms.get(roomId);
        if (room == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(room.getParticipants());
    }
}

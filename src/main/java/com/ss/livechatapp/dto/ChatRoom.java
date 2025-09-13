package com.ss.livechatapp.dto;

import java.util.HashSet;
import java.util.Set;

public class ChatRoom {

    private String roomId;
    private String roomName;
    private Set<String> participants = new HashSet<>();

    // No-args constructor
    public ChatRoom() {
    }

    // All-args constructor
    public ChatRoom(String roomId, String roomName, Set<String> participants) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.participants = participants;
    }

    // Getters and Setters
    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public Set<String> getParticipants() {
        return participants;
    }

    public void setParticipants(Set<String> participants) {
        this.participants = participants;
    }
}

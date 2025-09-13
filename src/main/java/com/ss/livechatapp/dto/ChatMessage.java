package com.ss.livechatapp.dto;

import java.time.LocalDateTime;

public class ChatMessage {

    private String sender;
    private String content;
    private MessageType type;
    private String timestamp;
    private String roomId;

    // Enum for message type
    public enum MessageType {
        CHAT, JOIN, LEAVE, TYPING
    }

    // No-args constructor
    public ChatMessage() {
    }

    // All-args constructor
    public ChatMessage(String sender, String content, MessageType type, String timestamp, String roomId) {
        this.sender = sender;
        this.content = content;
        this.type = type;
        this.timestamp = timestamp;
        this.roomId = roomId;
    }

    // Getters and Setters
    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public MessageType getType() {
        return type;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }
}

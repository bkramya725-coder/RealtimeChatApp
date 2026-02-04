package com.chat;

public class ChatMessage {
    private String sender;
    private String content;
    private String room;
    private String receiver; // for private chat
    private MessageType type;

    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE,
        PRIVATE
    }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }

    public MessageType getType() { return type; }
    public void setType(MessageType type) { this.type = type; }
}
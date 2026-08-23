package com.team.chatapp.controller;

import com.team.chatapp.model.Message;
import com.team.chatapp.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class ChatController {

    @Autowired
    private MessageRepository messageRepository;

    // Client sends to /app/send -> this method runs -> result is broadcast to /topic/messages
    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public Message sendMessage(Message incoming) {
        incoming.setTimestamp(LocalDateTime.now());
        if (incoming.getRoomName() == null || incoming.getRoomName().isBlank()) {
            incoming.setRoomName("general");
        }
        return messageRepository.save(incoming);
    }

    // GET /history -> last 50 messages, oldest first so the UI can just append them in order
    @GetMapping("/history")
    public List<Message> getHistory() {
        List<Message> latest50 = messageRepository.findTop50ByOrderByTimestampDesc();
        Collections.reverse(latest50);
        return latest50;
    }

    // GET /history/{roomName} -> all messages for a specific room
    @GetMapping("/history/{roomName}")
    public List<Message> getHistoryByRoom(@PathVariable String roomName) {
        return messageRepository.findByRoomName(roomName);
    }
}
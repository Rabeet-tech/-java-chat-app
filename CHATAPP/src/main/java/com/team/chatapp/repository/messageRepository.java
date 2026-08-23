package com.team.chatapp.repository;

import com.team.chatapp.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    // Spring Data JPA parses this method name and auto-generates the query
    // (SELECT * FROM messages WHERE room_name = ?) — no SQL needed.
    List<Message> findByRoomName(String roomName);
}

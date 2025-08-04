package com.Harish.ChatBox.controller;

import com.Harish.ChatBox.model.ChatMessage;
import com.Harish.ChatBox.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class ChatMessageController {

    @Autowired
    private ChatMessageRepository messageRepository;

    @PostMapping
    public ChatMessage saveMessage(@RequestBody ChatMessage message){
        if(message.getTimestamp()==null){
            message.setTimestamp(LocalDateTime.now());
        }
        return messageRepository.save(message);
    }

    @GetMapping("/{roomId}")
    public List<ChatMessage> getMessages(@PathVariable String roomId){
        return messageRepository.findByRoomId(roomId);
    }
}

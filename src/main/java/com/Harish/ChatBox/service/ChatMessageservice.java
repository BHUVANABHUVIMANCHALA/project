package com.Harish.ChatBox.service;


import com.Harish.ChatBox.Dto.ChatMessageDTO;
import com.Harish.ChatBox.model.ChatMessage;
import com.Harish.ChatBox.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatMessageservice {
    @Autowired
    private ChatMessageRepository chatMessageRepository;


  public ChatMessageDTO saveMessage(String room, ChatMessageDTO dto) {
        ChatMessage message = new ChatMessage();
        message.setRoomId(dto.getRoomId());;
        message.setSenderName(dto.getSender());
        message.setContent(dto.getContent());
        message.setTimestamp(LocalDateTime.now());

      chatMessageRepository.save(message);
        return dto;
    }

    public List<ChatMessage> getMessagesByRoomId(String roomId) {
        return chatMessageRepository.findByRoomId(roomId);
    }
    public void saveMessage(ChatMessage msg) {
        chatMessageRepository.save(msg);
    }


}

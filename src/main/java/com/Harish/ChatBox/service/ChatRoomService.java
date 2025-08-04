package com.Harish.ChatBox.service;

import com.Harish.ChatBox.entity.ChatRoom;
import com.Harish.ChatBox.repository.ChatRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatRoomService {
    @Autowired
    private ChatRoomRepository chatRoomRepository;

    public List<ChatRoom > getAllRooms() {

        return chatRoomRepository.findAll();
    }
    public ChatRoom createRoom(ChatRoom chatRoom) {
        return chatRoomRepository.save(chatRoom);
    }

    public ChatRoom updateRoom(Long id, ChatRoom chatRoom) {
        return chatRoomRepository.findById(id).map(existingRoom -> {
            existingRoom.setName(chatRoom.getName());
            return chatRoomRepository.save(existingRoom);
        }).orElse(null);
    }

    public void deleteRoom(Long id) {
        chatRoomRepository.deleteById(id);
    }
}


package com.Harish.ChatBox.controller;

import com.Harish.ChatBox.entity.ChatRoom;
import com.Harish.ChatBox.service.ChatRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class ChatRoomController {
    @Autowired
    private ChatRoomService chatRoomService;

    @GetMapping
    public List<ChatRoom> getAllRooms(){
        return chatRoomService.getAllRooms();
    }

    // POST: Create a new room
    @PostMapping
    public ChatRoom createRoom(@RequestBody ChatRoom chatRoom) {
        return chatRoomService.createRoom(chatRoom);
    }

    // PUT: Update an existing room
    @PutMapping("/{id}")
    public ResponseEntity<ChatRoom> updateRoom(@PathVariable Long id, @RequestBody ChatRoom chatRoom) {
        ChatRoom updatedRoom = chatRoomService.updateRoom(id, chatRoom);
        if (updatedRoom != null) {
            return ResponseEntity.ok(updatedRoom);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE: Delete a room
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        chatRoomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

}

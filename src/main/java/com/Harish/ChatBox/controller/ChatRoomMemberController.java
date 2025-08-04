package com.Harish.ChatBox.controller;


import com.Harish.ChatBox.entity.ChatRoom;
import com.Harish.ChatBox.entity.ChatRoomMember;
import com.Harish.ChatBox.entity.User;
import com.Harish.ChatBox.repository.ChatRoomMemberRepository;
import com.Harish.ChatBox.repository.ChatRoomRepository;
import com.Harish.ChatBox.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms/{roomId}/members")
public class ChatRoomMemberController {

    @Autowired
    private ChatRoomRepository chatRoomRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ChatRoomMemberRepository chatRoomMemberRepository;

    @PostMapping
    public ChatRoomMember addUserToRoom(@PathVariable Long roomId, @RequestParam Long userId){
        ChatRoom room=chatRoomRepository.findById(roomId).orElse(null);
        User user=userRepository.findById(userId).orElse(null);

        if (room==null||user==null)
            return null;

        ChatRoomMember member=new ChatRoomMember();
        member.setChatRoom(room);
        member.setUser(user);

        return chatRoomMemberRepository.save(member);
    }

    @GetMapping
    public List<ChatRoomMember> getMembers(@PathVariable Long roomId){
        return chatRoomMemberRepository.findByChatRoomId(roomId);
    }

    @DeleteMapping("/{userId}")
    public  void removeUserFromRoom(@PathVariable Long roomId,@PathVariable Long userId){
        ChatRoomMember member=chatRoomMemberRepository.findByChatRoomIdAndUserId(roomId,userId);

        if (member!=null){
            chatRoomMemberRepository.delete(member);
        }
    }
}

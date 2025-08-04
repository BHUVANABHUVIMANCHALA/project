package com.Harish.ChatBox.repository;

import com.Harish.ChatBox.entity.ChatRoomMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRoomMemberRepository extends JpaRepository<ChatRoomMember,Long> {
    List<ChatRoomMember> findByChatRoomId(Long roomId);

    ChatRoomMember findByChatRoomIdAndUserId(Long roomId,Long userId);
}

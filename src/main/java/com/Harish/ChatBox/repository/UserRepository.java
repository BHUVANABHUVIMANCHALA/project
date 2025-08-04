package com.Harish.ChatBox.repository;

import com.Harish.ChatBox.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}

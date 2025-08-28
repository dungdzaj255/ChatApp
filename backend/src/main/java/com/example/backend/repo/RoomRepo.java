package com.example.backend.repo;

import com.example.backend.model.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepo extends JpaRepository<ChatRoom, Long> {
    Optional<ChatRoom> findByName(String name);
}

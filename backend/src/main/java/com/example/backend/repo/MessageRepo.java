package com.example.backend.repo;

import com.example.backend.model.Message;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface MessageRepo extends JpaRepository<Message, Long> {
    @Query("select m from Message m where m.room.id=:roomId order by m.createdAt asc")
    List<Message> findByRoomOrder(@Param("roomId") Long roomId, Pageable pageable);
}

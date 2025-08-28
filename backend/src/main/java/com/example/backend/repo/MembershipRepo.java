package com.example.backend.repo;

import com.example.backend.model.RoomMembership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MembershipRepo extends JpaRepository<RoomMembership, Long> {
    boolean existsByUserIdAndRoomId(Long uid, Long rid);
}

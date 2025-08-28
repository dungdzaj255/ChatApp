package com.example.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

// RoomMembership.java  (optional nhưng hữu ích)
@Entity
@Table(name = "room_members",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "room_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomMembership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private User user;
    @ManyToOne(optional = false)
    private ChatRoom room;
    private Instant joinedAt = Instant.now();
}
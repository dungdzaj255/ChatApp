package com.example.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

// Message.java
@Entity
@Table(name = "messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private ChatRoom room;
    @ManyToOne(optional = false)
    private User sender;

    @Column(nullable = false, length = 2000)
    private String content;
    private Instant createdAt = Instant.now();
}

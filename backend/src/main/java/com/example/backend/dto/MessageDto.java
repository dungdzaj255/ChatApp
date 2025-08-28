package com.example.backend.dto;

import com.example.backend.model.Message;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter @Builder
public class MessageDto {
    private Long id;
    private Long roomId;
    private String roomName;
    private Long senderId;
    private String sender;
    private String content;
    private Instant createdAt;

    public static MessageDto of(Message m) {
        return MessageDto.builder()
                .id(m.getId())
                .roomId(m.getRoom().getId())
                .roomName(m.getRoom().getName())
                .senderId(m.getSender().getId())
                .sender(m.getSender().getUsername())
                .content(m.getContent())
                .createdAt(m.getCreatedAt())
                .build();
    }
}
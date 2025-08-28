package com.example.backend.service.impl;

import com.example.backend.dto.MessageDto;
import com.example.backend.dto.SendMessageReq;
import com.example.backend.model.ChatRoom;
import com.example.backend.model.Message;
import com.example.backend.model.User;
import com.example.backend.repo.MessageRepo;
import com.example.backend.repo.RoomRepo;
import com.example.backend.repo.UserRepo;
import com.example.backend.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {
    @Autowired
    private RoomRepo roomRepo;
    @Autowired
    private MessageRepo msgRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private SimpMessagingTemplate broker;  // để publish ra topic

    @Transactional
    public MessageDto send(Long senderId, SendMessageReq req) {
        User sender = userRepo.findById(senderId).orElseThrow();
        ChatRoom room = roomRepo.findById(req.getRoomId()).orElseThrow();

        Message m = msgRepo.save(Message.builder()
                .room(room).sender(sender).content(req.getContent()).build());

        MessageDto dto = MessageDto.of(m);
        // broadcast cho mọi người trong room
        broker.convertAndSend("/topic/rooms/" + room.getId(), dto);
        return dto;
    }

    @Transactional(readOnly = true)
    public List<MessageDto> history(Long roomId, int limit) {
        return msgRepo.findByRoomOrder(roomId, PageRequest.of(0, limit))
                .stream().map(MessageDto::of).toList();
    }
}

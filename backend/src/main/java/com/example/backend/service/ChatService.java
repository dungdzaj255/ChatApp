package com.example.backend.service;

import com.example.backend.dto.MessageDto;
import com.example.backend.dto.SendMessageReq;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ChatService {
    MessageDto send(Long senderId, SendMessageReq req);

    List<MessageDto> history(Long roomId, int limit);
}

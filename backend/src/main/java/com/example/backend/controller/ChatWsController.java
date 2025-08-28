package com.example.backend.controller;

import com.example.backend.dto.SendMessageReq;
import com.example.backend.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class ChatWsController {
    private final ChatService chatService;

    // Client gửi đến /app/chat.send
    @MessageMapping("/chat.send")
    public void onSend(@Payload SendMessageReq req,
                       Principal principal) {
        // principal.getName() là username
        Long uid = Long.parseLong(((UsernamePasswordAuthenticationToken)principal).getName());
        chatService.send(uid, req);
    }
}

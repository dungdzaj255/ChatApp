package com.example.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SendMessageReq {
    private Long roomId;
    private String content;
}

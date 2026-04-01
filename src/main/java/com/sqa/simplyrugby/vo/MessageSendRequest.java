package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class MessageSendRequest {
    private String toEmail;
    private String subject;
    private String content;
}
package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class MessageReplyRequest {
    private String messageId;
    private String content;
}
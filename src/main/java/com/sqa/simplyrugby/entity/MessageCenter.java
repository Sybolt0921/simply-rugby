package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import java.util.Date;

@Data
@TableName("message_center")
public class MessageCenter {

    @TableId(type = IdType.ASSIGN_ID)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long fromUserId;

    private String fromEmail;
    private String fromName;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long toUserId;

    private String toEmail;
    private String toName;

    private String subject;
    private String content;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long parentId;

    private Integer isRead;
    private Integer deletedBySender;
    private Integer deletedByReceiver;

    private Date createdAt;
    private Date updatedAt;
}
package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("squad_member")
public class SquadMember {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String squadType;
    private Long userId;
    private String userName;
    private String userEmail;
    private String roleCode;

    private Long teamId;
    private String teamName;

    private String primaryPosition;
    private String squadStatus;

    private Date createdAt;
    private Date updatedAt;
}
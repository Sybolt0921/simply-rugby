package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("team")
public class Team {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String teamName;
    private String teamCode;
    private String squadType;
    private Integer status;
    private Long createdBy;

    private Date createdAt;
    private Date updatedAt;
}
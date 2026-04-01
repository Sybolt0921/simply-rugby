package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("team_standing")
public class TeamStanding {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String teamName;
    private Integer played;
    private Integer won;
    private Integer drawn;
    private Integer lost;
    private Integer points;
    private Integer rankNo;
    private String season;

    private Date createdAt;
    private Date updatedAt;
}
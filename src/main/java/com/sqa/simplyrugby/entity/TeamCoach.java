package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("team_coach")
public class TeamCoach {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long teamId;
    private Long coachUserId;
    private String coachName;
    private String coachEmail;

    private Date createdAt;
    private Date updatedAt;
}
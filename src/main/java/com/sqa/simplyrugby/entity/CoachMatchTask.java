package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("coach_match_task")
public class CoachMatchTask {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long fixtureId;
    private String squadType;
    private String opponentName;
    private String matchDate;
    private String kickOffTime;
    private String location;
    private String approvalStatus;
    private String coachSubmitStatus;

    private Date createdAt;
    private Date updatedAt;
}
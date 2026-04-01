package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("coach_match_selection")
public class CoachMatchSelection {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long taskId;
    private Long fixtureId;
    private String squadType;
    private Long playerUserId;
    private String playerName;
    private String playerEmail;
    private String selectedPosition;
    private String selectionStatus;

    private Date createdAt;
    private Date updatedAt;
}
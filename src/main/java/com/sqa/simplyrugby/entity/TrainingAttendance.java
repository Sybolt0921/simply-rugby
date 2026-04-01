package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("training_attendance")
public class TrainingAttendance {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long trainingId;
    private Long playerUserId;
    private String playerName;
    private Integer isPresent;
    private String absenceReason;

    private Date createdAt;
    private Date updatedAt;
}
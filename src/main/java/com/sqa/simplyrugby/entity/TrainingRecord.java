package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("training_record")
public class TrainingRecord {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long coachUserId;
    private String coachName;
    private String squadType;

    private Date trainingDate;
    private String trainingTime;
    private String location;
    private String skillsActivities;
    private String playersPresentText;
    private String accidentsInjuries;

    private Date createdAt;
    private Date updatedAt;
}
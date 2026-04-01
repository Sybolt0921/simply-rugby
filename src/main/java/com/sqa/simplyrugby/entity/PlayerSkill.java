package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("player_skill")
public class PlayerSkill {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String playerName;
    private String position;
    private String imagePath;
    private String coachComment;

    // 原有5项
    private Integer passing;
    private Integer tackling;
    private Integer kicking;
    private Integer speed;
    private Integer strength;

    // 新增6项，凑成11维
    private Integer agility;
    private Integer awareness;
    private Integer handling;
    private Integer supportRun;
    private Integer discipline;
    private Integer fitness;
}
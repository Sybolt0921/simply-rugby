package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("player_stats")
public class PlayerStats {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long userId;
    private String playerName;
    private String position;
    private String squadType;
    private Integer points;
    private Integer tries;
    private Integer tackles;
    private Integer appearances;
    private String season;

    private Date createdAt;
    private Date updatedAt;
}
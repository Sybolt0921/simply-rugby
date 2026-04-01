package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 比赛赛程实体类
 */
@Data
@Accessors(chain = true)
@TableName("fixture")
public class Fixture {

    /**
     * 赛程ID（雪花算法生成）
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 比赛类型 (如: League Game, Friendly Match)
     */
    private String matchType;

    /**
     * 主队名称
     */
    private String homeTeam;

    /**
     * 主队Logo路径
     */
    private String homeLogo;

    /**
     * 客队名称
     */
    private String awayTeam;

    /**
     * 客队Logo路径
     */
    private String awayLogo;

    /**
     * 比赛时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date matchDate;

    /**
     * 比赛地点
     */
    private String location;

    /**
     * 申请人 / 提议人
     */
    private String proposerName;

    /**
     * 赛程状态：PENDING / APPROVED / REJECTED
     */
    private String status;

    /**
     * 参赛人员名单
     */
    private String playerList;

    /**
     * 比赛结果/赛后简报
     */
    private String matchResult;

    /**
     * 赛后图片地址
     */
    private String matchImage;

    /**
     * 这里你的控制器里借用 squad 做消息收件人
     */
    private String squad;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updatedAt;
}
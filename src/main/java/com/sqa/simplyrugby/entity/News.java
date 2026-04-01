package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("news")
public class News {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String title;
    private String summary;
    private String content;
    private String coverImage;
    private String type;

    private Long authorId;
    private String authorName;
    private String authorRole;

    private Long relatedFixtureId;

    /**
     * 1 发布, 0 草稿
     */
    private Integer status;

    private Date publishTime;
    private Date createdAt;
    private Date updatedAt;
}
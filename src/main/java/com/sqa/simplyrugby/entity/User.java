package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("user")
public class User {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String nickName;

    private String realName;

    private String email;

    private String password;

    private String salt;

    private String avatar = "image/default-ball.png";

    /**
     * 对应枚举 UserRole 中的值
     * SUPER_ADMIN / CHAIRMAN / SECRETARY / FIXTURE_SECRETARY / COACH ...
     */
    private String roleCode;

    /**
     * 注册时输入的邀请码
     */
    private String inviteCode;

    /**
     * 系统生成的一人一个唯一 SRU 码
     */
    private String sruCode;

    /**
     * 1 正常，0 禁用
     */
    private Integer status = 1;

    private Date createDate;

    private Date updateDate;
}
package com.sqa.simplyrugby.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("func")
public class Func {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 菜单/功能名称
     */
    private String name;

    /**
     * 功能编码
     */
    private String code;

    /**
     * 接口路径
     */
    private String api;

    /**
     * 请求方法
     */
    private String method;
}
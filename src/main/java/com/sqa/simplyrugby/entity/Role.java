package com.sqa.simplyrugby.entity; // 请替换为你的实际包路径

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 角色实体类
 */
@Data
@Accessors(chain = true)
@TableName("roles")
public class Role {

    /**
     * 角色ID（雪花算法生成）
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 角色名称，如 管理员
     */
    private String viewName;

    /**
     * 角色标识，如 ADMIN
     */
    private String name;

    /**
     * 状态: 1正常 0禁用
     */
    private Integer status;

    /**
     * 数据权限: 1全部 2部门及子部门 3部门 4仅本人 5自定义
     */
    private Integer dataScope;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;
}
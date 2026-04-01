package com.sqa.simplyrugby.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.google.common.collect.Lists;
import lombok.Data;

import java.util.List;

/**
 * 权限/功能实体类
 */
@Data
public class MenuVO {

    /**
     * 权限ID（雪花算法生成）
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 父权限ID，0 表示根节点
     */
    private Long parentId;

    /**
     * 权限名称
     */
    private String name;

    /**
     * 新增：功能编码
     * 这是为了兼容你现在 Func.java 里的 code 字段，不影响原有功能
     */
    private String code;

    /**
     * 类型: 1目录 2菜单 3按钮 4接口
     */
    private Integer type;

    /**
     * 前端路径（菜单使用）
     */
    private String path;

    /**
     * 后端接口地址（接口权限）
     */
    private String api;

    /**
     * HTTP 方法: GET/POST/PUT/DELETE
     */
    private String method;

    /**
     * 权限标识，如 user:view, user:add
     */
    private String funcKey;

    /**
     * 图标
     */
    private String icon;

    private String parentName;

    /**
     * 排序
     */
    private List<MenuVO> children = Lists.newArrayList();
}

//package com.sqa.simplyrugby.vo; // 请替换为你的实际包路径
//
//import com.baomidou.mybatisplus.annotation.*;
//import com.google.common.collect.Lists;
//import lombok.Data;
//
//import java.util.List;
//
///**
// * 权限/功能实体类
// */
//@Data
//public class MenuVO {
//
//
//    /**
//     * 权限ID（雪花算法生成）
//     */
//    @TableId(type = IdType.ASSIGN_ID)
//    private Long id;
//
//    /**
//     * 父权限ID，0 表示根节点
//     */
//    private Long parentId;
//
//    /**
//     * 权限名称
//     */
//    private String name;
//
//    /**
//     * 类型: 1目录 2菜单 3按钮 4接口
//     */
//    private Integer type;
//
//    /**
//     * 前端路径（菜单使用）
//     */
//    private String path;
//
//    /**
//     * 后端接口地址（接口权限）
//     */
//    private String api;
//
//    /**
//     * HTTP 方法: GET/POST/PUT/DELETE
//     */
//    private String method;
//
//    /**
//     * 权限标识，如 user:view, user:add
//     */
//    private String funcKey;
//
//    /**
//     * 图标
//     */
//    private String icon;
//
//    private String parentName;
//
//    /**
//     * 排序
//     */
//
//    List<MenuVO> children = Lists.newArrayList();
//
//}
//

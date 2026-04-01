package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.Role;

import java.util.List;

public interface RoleService extends IService<Role> {

    Integer addRole(Role role);

    Integer updateRole(Role role);

    Integer deleteRole(Long id);

    Role getRoleById(Long id);

    List<Role> getAllRole();
}
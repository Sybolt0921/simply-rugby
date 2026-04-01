package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.Role;
import com.sqa.simplyrugby.mapper.RoleMapper;
import com.sqa.simplyrugby.service.RoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Resource
    private RoleMapper roleMapper;

    @Override
    public Integer addRole(Role role) {
        Date now = new Date();
        role.setCreatedAt(now);
        role.setUpdatedAt(now);
        boolean flag = this.save(role);
        return flag ? 0 : 1;
    }

    @Override
    public Integer updateRole(Role role) {
        role.setUpdatedAt(new Date());
        boolean flag = this.updateById(role);
        return flag ? 0 : 1;
    }

    @Override
    public Integer deleteRole(Long id) {
        boolean flag = this.removeById(id);
        return flag ? 0 : 1;
    }

    @Override
    public Role getRoleById(Long id) {
        return this.getById(id);
    }

    @Override
    public List<Role> getAllRole() {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("id");
        return this.list(queryWrapper);
    }
}
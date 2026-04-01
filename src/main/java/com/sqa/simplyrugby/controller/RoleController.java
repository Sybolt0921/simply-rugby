// com/sqa/simplyrugby/controller/RoleController.java
package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.Role;
import com.sqa.simplyrugby.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping("/add")
    @ResponseBody
    public Result<Role> addRole(@RequestBody Role role) {
        Integer status = roleService.addRole(role);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Role> updateRole(@RequestBody Role role) {
        Integer status = roleService.updateRole(role);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/delete")
    @ResponseBody
    public Result<Role> deleteRole(Long id) {
        Integer status = roleService.deleteRole(id);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @GetMapping("/getDetail")
    @ResponseBody
    public Result<Role> getRoleById(Long id) {
        Role role = roleService.getRoleById(id);
        return Result.success(role);
    }

    @GetMapping("/getList")
    @ResponseBody
    public Result<List<Role>> getList() {
        List<Role> list = roleService.getAllRole();
        return Result.success(list);
    }
}
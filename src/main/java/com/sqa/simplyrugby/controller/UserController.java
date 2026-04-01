package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.common.ResultCode;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.service.UserService;
import com.sqa.simplyrugby.vo.LoginRequest;
import com.sqa.simplyrugby.vo.LoginVO;
import com.sqa.simplyrugby.vo.RegisterRequest;
import com.sqa.simplyrugby.vo.ResetPasswordRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.sqa.simplyrugby.vo.RegisterRequest;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    @ResponseBody
    public Result register(@RequestBody RegisterRequest request) {
        Integer status = userService.register(request);
        if (status == 0) return Result.success();
        if (status == 1) return Result.failed(ResultCode.USER_HAS_EXISTED);
        if (status == 2) return Result.failed("Invalid invitation code");
        if (status == 3) return Result.failed("Missing or invalid parameters");
        if (status == 4) return Result.failed("The two passwords do not match");
        return Result.failed(ResultCode.USER_REGISTER_ERROR);
    }

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginRequest request) {
        try {
            LoginVO loginVO = userService.login(request);
            if (loginVO == null) {
                return Result.failed(ResultCode.PARAM_ERROR);
            }
            return Result.success(loginVO);
        } catch (RuntimeException e) {
            String msg = e.getMessage();
            if ("USER_NOT_EXIST".equals(msg)) {
                return Result.failed(ResultCode.USER_NOT_EXIST);
            }
            if ("USER_PASSWORD_ERROR".equals(msg)) {
                return Result.failed(ResultCode.USER_PASSWORD_ERROR);
            }
            if ("USER_ACCOUNT_FORBIDDEN".equals(msg)) {
                return Result.failed(ResultCode.USER_ACCOUNT_FORBIDDEN);
            }
            return Result.failed("Login failed");
        }
    }

    @PostMapping("/resetPassword")
    public Result<?> resetPassword(@RequestBody ResetPasswordRequest request) {
        Integer status = userService.resetPassword(request);

        if (status == 0) {
            return Result.success();
        }
        if (status == 1) {
            return Result.failed(ResultCode.USER_EMAIL_NOT_EXIST);
        }
        if (status == 3) {
            return Result.failed(ResultCode.PARAM_ERROR);
        }
        if (status == 4) {
            return Result.failed("The two passwords do not match");
        }
        return Result.failed(ResultCode.USER_RESET_PASSWORD_ERROR);
    }

    @GetMapping("/getUserInfo")
    public Result<User> getUserInfo() {
        User user = userService.getUserInfo();
        return Result.success(user);
    }

    @GetMapping("/page")
    public Result<IPage<User>> page(
            @RequestParam(required = false) Integer pageNum,
            @RequestParam(required = false) Integer pageSize,
            @RequestParam(required = false) String keyWords) {
        IPage<User> page = userService.getUsersPage(pageNum, pageSize, keyWords);
        return Result.success(page);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody User user) {
        Integer status = userService.addUserByAdmin(user);
        if (status == 0) {
            return Result.success();
        }
        if (status == 1) {
            return Result.failed(ResultCode.USER_HAS_EXISTED);
        }
        if (status == 3) {
            return Result.failed(ResultCode.PARAM_ERROR);
        }
        return Result.failed("Add user failed");
    }

    @PostMapping("/update")
    public Result<?> update(@RequestBody User user) {
        Integer status = userService.updateUser(user);
        if (status == 0) {
            return Result.success();
        }
        if (status == 2) {
            return Result.failed("Email already exists");
        }
        return Result.failed("Update failed");
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        Integer status = userService.deleteUser(id);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed("Delete failed");
    }
}
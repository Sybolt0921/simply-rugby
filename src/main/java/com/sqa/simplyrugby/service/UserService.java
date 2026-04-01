package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.vo.LoginRequest;
import com.sqa.simplyrugby.vo.LoginVO;
import com.sqa.simplyrugby.vo.RegisterRequest;
import com.sqa.simplyrugby.vo.ResetPasswordRequest;

public interface UserService extends IService<User> {

    Integer register(RegisterRequest request);

    LoginVO login(LoginRequest request);

    Integer resetPassword(ResetPasswordRequest request);

    User getUserInfo();

    IPage<User> getUsersPage(Integer pageNum, Integer pageSize, String keyWords);

    Integer updateUser(User user);

    Integer deleteUser(Long id);

    Integer addUserByAdmin(User user);

    boolean existsByEmail(String email);

    boolean existsBySruCode(String sruCode);
}
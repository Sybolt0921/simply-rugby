package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.common.BaseContext;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.mapper.UserMapper;
import com.sqa.simplyrugby.service.UserService;
import com.sqa.simplyrugby.utils.InviteCodeUtil;
import com.sqa.simplyrugby.utils.JwtUtil;
import com.sqa.simplyrugby.utils.SruCodeUtil;
import com.sqa.simplyrugby.vo.LoginRequest;
import com.sqa.simplyrugby.vo.LoginVO;
import com.sqa.simplyrugby.vo.RegisterRequest;
import com.sqa.simplyrugby.vo.ResetPasswordRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public Integer register(RegisterRequest request) {
        if (request == null) {
            return 3;
        }

        String email = trim(request.getEmail());
        String password = trim(request.getPassword());
        String confirmPassword = trim(request.getConfirmPassword());
        String nickName = trim(request.getNickName());
        String realName = trim(request.getRealName());
        String inviteCode = trim(request.getInviteCode());

        if (!StringUtils.hasText(email) ||
                !StringUtils.hasText(password) ||
                !StringUtils.hasText(confirmPassword)) {
            return 3;
        }

        if (!password.equals(confirmPassword)) {
            return 4;
        }

        if (existsByEmail(email)) {
            return 1;
        }

        String roleCode;
        if (!StringUtils.hasText(inviteCode)) {
            roleCode = "NON_PLAYING";
        } else {
            roleCode = InviteCodeUtil.getRoleCodeByInviteCode(inviteCode);
            if (!StringUtils.hasText(roleCode)) {
                return 2;
            }
        }

        User user = new User();
        user.setEmail(email);
        user.setNickName(StringUtils.hasText(nickName) ? nickName : realName);
        user.setRealName(realName);
        user.setPassword(sha256(password));
        user.setInviteCode(inviteCode);
        user.setRoleCode(roleCode);
        user.setAvatar("image/default-ball.png");
        user.setStatus(1);
        user.setCreateDate(new Date());
        user.setUpdateDate(new Date());
        user.setSruCode(generateUniqueSruCode());

        return this.save(user) ? 0 : 5;
    }

    @Override
    public LoginVO login(LoginRequest request) {
        if (request == null || !StringUtils.hasText(request.getEmail()) || !StringUtils.hasText(request.getPassword())) {
            return null;
        }

        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getEmail, trim(request.getEmail()))
                .last("limit 1"));

        if (user == null) {
            throw new RuntimeException("USER_NOT_EXIST");
        }

        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new RuntimeException("USER_ACCOUNT_FORBIDDEN");
        }

        String inputPassword = sha256(trim(request.getPassword()));
        if (!inputPassword.equals(user.getPassword())) {
            throw new RuntimeException("USER_PASSWORD_ERROR");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("email", user.getEmail());
        claims.put("roleCode", user.getRoleCode());

        String token = JwtUtil.createJwt(claims);

        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setUserId(user.getId());
        vo.setNickName(user.getNickName());
        vo.setEmail(user.getEmail());
        vo.setAvatar(user.getAvatar());
        vo.setRoleCode(user.getRoleCode());
        vo.setSruCode(user.getSruCode());
        return vo;
    }

    @Override
    public Integer resetPassword(ResetPasswordRequest request) {
        if (request == null) {
            return 3;
        }

        String email = trim(request.getEmail());
        String newPassword = trim(request.getNewPassword());
        String confirmPassword = trim(request.getConfirmPassword());

        if (!StringUtils.hasText(email) || !StringUtils.hasText(newPassword) || !StringUtils.hasText(confirmPassword)) {
            return 3;
        }

        if (!newPassword.equals(confirmPassword)) {
            return 4;
        }

        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getEmail, email)
                .last("limit 1"));

        if (user == null) {
            return 1;
        }

        user.setPassword(sha256(newPassword));
        user.setUpdateDate(new Date());
        return this.updateById(user) ? 0 : 2;
    }

    @Override
    public User getUserInfo() {
        Long userId = BaseContext.getUserIdThreadLocal();
        if (userId == null) {
            return null;
        }
        return this.getById(userId);
    }

    @Override
    public IPage<User> getUsersPage(Integer pageNum, Integer pageSize, String keyWords) {
        int current = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;

        Page<User> page = new Page<>(current, size);

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyWords)) {
            wrapper.and(w -> w.like(User::getNickName, keyWords)
                    .or()
                    .like(User::getRealName, keyWords)
                    .or()
                    .like(User::getEmail, keyWords)
                    .or()
                    .like(User::getRoleCode, keyWords)
                    .or()
                    .like(User::getSruCode, keyWords));
        }
        wrapper.orderByDesc(User::getCreateDate);

        return this.page(page, wrapper);
    }

    @Override
    public Integer updateUser(User user) {
        if (user == null || user.getId() == null) {
            return 1;
        }

        User dbUser = this.getById(user.getId());
        if (dbUser == null) {
            return 1;
        }

        if (StringUtils.hasText(user.getNickName())) {
            dbUser.setNickName(user.getNickName().trim());
        }
        if (StringUtils.hasText(user.getRealName())) {
            dbUser.setRealName(user.getRealName().trim());
        }
        if (StringUtils.hasText(user.getEmail())) {
            String newEmail = user.getEmail().trim();
            User sameEmailUser = this.getOne(new LambdaQueryWrapper<User>()
                    .eq(User::getEmail, newEmail)
                    .ne(User::getId, user.getId())
                    .last("limit 1"));
            if (sameEmailUser != null) {
                return 2;
            }
            dbUser.setEmail(newEmail);
        }
        if (StringUtils.hasText(user.getAvatar())) {
            dbUser.setAvatar(user.getAvatar().trim());
        }
        if (StringUtils.hasText(user.getRoleCode())) {
            dbUser.setRoleCode(user.getRoleCode().trim());
        }
        if (user.getStatus() != null) {
            dbUser.setStatus(user.getStatus());
        }
        if (StringUtils.hasText(user.getPassword())) {
            dbUser.setPassword(sha256(user.getPassword().trim()));
        }

        dbUser.setUpdateDate(new Date());
        return this.updateById(dbUser) ? 0 : 3;
    }

    @Override
    public Integer deleteUser(Long id) {
        if (id == null) {
            return 1;
        }
        return this.removeById(id) ? 0 : 2;
    }

    @Override
    public Integer addUserByAdmin(User user) {
        if (user == null || !StringUtils.hasText(user.getEmail()) || !StringUtils.hasText(user.getPassword())) {
            return 3;
        }

        if (existsByEmail(user.getEmail().trim())) {
            return 1;
        }

        if (!StringUtils.hasText(user.getRoleCode())) {
            user.setRoleCode("NON_PLAYING");
        }

        if (!StringUtils.hasText(user.getAvatar())) {
            user.setAvatar("image/default-ball.png");
        }

        user.setEmail(user.getEmail().trim());
        user.setPassword(sha256(user.getPassword().trim()));
        user.setSruCode(generateUniqueSruCode());
        user.setStatus(user.getStatus() == null ? 1 : user.getStatus());
        user.setCreateDate(new Date());
        user.setUpdateDate(new Date());

        return this.save(user) ? 0 : 2;
    }

    @Override
    public boolean existsByEmail(String email) {
        if (!StringUtils.hasText(email)) {
            return false;
        }
        Long count = this.baseMapper.selectCount(new LambdaQueryWrapper<User>()
                .eq(User::getEmail, email.trim()));
        return count != null && count > 0;
    }

    @Override
    public boolean existsBySruCode(String sruCode) {
        if (!StringUtils.hasText(sruCode)) {
            return false;
        }
        Long count = this.baseMapper.selectCount(new LambdaQueryWrapper<User>()
                .eq(User::getSruCode, sruCode.trim()));
        return count != null && count > 0;
    }

    private String generateUniqueSruCode() {
        String sruCode;
        do {
            sruCode = SruCodeUtil.generate();
        } while (existsBySruCode(sruCode));
        return sruCode;
    }

    private String trim(String str) {
        return str == null ? null : str.trim();
    }

    private String sha256(String str) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Password encryption failed");
        }
    }
}
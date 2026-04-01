package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class RegisterRequest {
    private String nickName;
    private String realName;
    private String email;
    private String password;
    private String confirmPassword;
    private String inviteCode;
}
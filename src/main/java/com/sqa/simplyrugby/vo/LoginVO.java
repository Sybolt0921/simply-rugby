package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class LoginVO {
    private String token;
    private Long userId;
    private String nickName;
    private String email;
    private String avatar;
    private String roleCode;
    private String sruCode;
}
package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.MemberProfile;

public interface MemberProfileService extends IService<MemberProfile> {

    MemberProfile getMyProfile();

    Integer saveMyProfile(MemberProfile memberProfile);
}
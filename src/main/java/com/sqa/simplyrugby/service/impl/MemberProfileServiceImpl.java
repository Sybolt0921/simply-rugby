package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.common.BaseContext;
import com.sqa.simplyrugby.entity.MemberProfile;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.mapper.MemberProfileMapper;
import com.sqa.simplyrugby.service.MemberProfileService;
import com.sqa.simplyrugby.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class MemberProfileServiceImpl extends ServiceImpl<MemberProfileMapper, MemberProfile> implements MemberProfileService {

    @Autowired
    private UserService userService;

    @Override
    public MemberProfile getMyProfile() {
        Long userId = BaseContext.getUserIdThreadLocal();
        if (userId == null) {
            return null;
        }

        MemberProfile profile = this.getOne(new LambdaQueryWrapper<MemberProfile>()
                .eq(MemberProfile::getUserId, userId)
                .last("limit 1"));

        if (profile != null) {
            return profile;
        }

        User user = userService.getById(userId);
        if (user == null) {
            return null;
        }

        MemberProfile emptyProfile = new MemberProfile();
        emptyProfile.setUserId(userId);
        emptyProfile.setFormType(resolveFormType(user.getRoleCode()));
        emptyProfile.setName(user.getRealName());
        emptyProfile.setEmail(user.getEmail());
        emptyProfile.setSruNumber(user.getSruCode());
        return emptyProfile;
    }

    @Override
    public Integer saveMyProfile(MemberProfile memberProfile) {
        Long userId = BaseContext.getUserIdThreadLocal();
        if (userId == null || memberProfile == null) {
            return 1;
        }

        User user = userService.getById(userId);
        if (user == null) {
            return 1;
        }

        MemberProfile dbProfile = this.getOne(new LambdaQueryWrapper<MemberProfile>()
                .eq(MemberProfile::getUserId, userId)
                .last("limit 1"));

        String formType = resolveFormType(user.getRoleCode());

        if (dbProfile == null) {
            memberProfile.setUserId(userId);
            memberProfile.setFormType(formType);
            if (!StringUtils.hasText(memberProfile.getEmail())) {
                memberProfile.setEmail(user.getEmail());
            }
            if (!StringUtils.hasText(memberProfile.getSruNumber())) {
                memberProfile.setSruNumber(user.getSruCode());
            }
            return this.save(memberProfile) ? 0 : 2;
        } else {
            memberProfile.setId(dbProfile.getId());
            memberProfile.setUserId(userId);
            memberProfile.setFormType(formType);
            if (!StringUtils.hasText(memberProfile.getEmail())) {
                memberProfile.setEmail(user.getEmail());
            }
            if (!StringUtils.hasText(memberProfile.getSruNumber())) {
                memberProfile.setSruNumber(user.getSruCode());
            }
            return this.updateById(memberProfile) ? 0 : 2;
        }
    }

    private String resolveFormType(String roleCode) {
        if ("JUNIOR_PLAYER".equals(roleCode)) {
            return "JUNIOR";
        }
        if ("NON_PLAYING".equals(roleCode)) {
            return "NON_PLAYER";
        }
        return "NON_PLAYER";
    }
}
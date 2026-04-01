package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.MemberProfile;
import com.sqa.simplyrugby.service.MemberProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/memberProfile")
public class MemberProfileController {

    @Autowired
    private MemberProfileService memberProfileService;

    @GetMapping("/my")
    public Result<MemberProfile> my() {
        return Result.success(memberProfileService.getMyProfile());
    }

    @PostMapping("/save")
    public Result<?> save(@RequestBody MemberProfile memberProfile) {
        Integer status = memberProfileService.saveMyProfile(memberProfile);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed("Save member profile failed");
    }
}
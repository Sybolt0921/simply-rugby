package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.sqa.simplyrugby.common.BaseContext;
import com.sqa.simplyrugby.entity.SquadMember;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.mapper.SquadMemberMapper;
import com.sqa.simplyrugby.service.SquadMemberService;
import com.sqa.simplyrugby.service.UserService;
import com.sqa.simplyrugby.vo.SquadAssignRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class SquadMemberServiceImpl implements SquadMemberService {

    @Autowired
    private SquadMemberMapper squadMemberMapper;

    @Autowired
    private UserService userService;

    private static final List<String> POSITION_LIST = Arrays.asList(
            "Full back", "Wing", "Centre", "Fly half", "Scrum half",
            "Hooker", "Prop", "2nd row", "Back row"
    );

    private static final List<String> STATUS_LIST = Arrays.asList(
            "Starter", "Bench", "Reserve", "Injured"
    );

    @Override
    public Integer assignByEmail(SquadAssignRequest request) {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null || request == null) {
            return 1;
        }

        if (!StringUtils.hasText(request.getSquadType())
                || !StringUtils.hasText(request.getEmail())
                || !StringUtils.hasText(request.getPrimaryPosition())) {
            return 2;
        }

        if (!POSITION_LIST.contains(request.getPrimaryPosition().trim())) {
            return 3;
        }

        User user = userService.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getEmail, request.getEmail().trim())
                .last("limit 1"));

        if (user == null) {
            return 4;
        }

        if ("Senior".equalsIgnoreCase(request.getSquadType().trim())
                && !"SENIOR_PLAYER".equals(user.getRoleCode())) {
            return 5;
        }

        if ("Junior".equalsIgnoreCase(request.getSquadType().trim())
                && !"JUNIOR_PLAYER".equals(user.getRoleCode())) {
            return 6;
        }

        SquadMember exists = squadMemberMapper.selectOne(new LambdaQueryWrapper<SquadMember>()
                .eq(SquadMember::getSquadType, request.getSquadType().trim())
                .eq(SquadMember::getUserId, user.getId())
                .last("limit 1"));

        if (exists != null) {
            return 7;
        }

        SquadMember member = new SquadMember();
        member.setId(IdWorker.getId());
        member.setSquadType(request.getSquadType().trim());
        member.setUserId(user.getId());
        member.setUserName(resolveUserName(user));
        member.setUserEmail(user.getEmail());
        member.setRoleCode(user.getRoleCode());
        member.setPrimaryPosition(request.getPrimaryPosition().trim());
        member.setSquadStatus("Bench");

        return squadMemberMapper.insert(member) > 0 ? 0 : 8;
    }

    @Override
    public List<SquadMember> listBySquadType(String squadType) {
        if (!StringUtils.hasText(squadType)) {
            return Collections.emptyList();
        }

        return squadMemberMapper.selectList(new LambdaQueryWrapper<SquadMember>()
                .eq(SquadMember::getSquadType, squadType.trim())
                .orderByAsc(SquadMember::getUserName));
    }

    @Override
    public Integer updatePosition(Long id, String primaryPosition) {
        if (id == null || !StringUtils.hasText(primaryPosition)) {
            return 1;
        }

        if (!POSITION_LIST.contains(primaryPosition.trim())) {
            return 2;
        }

        SquadMember member = squadMemberMapper.selectById(id);
        if (member == null) {
            return 3;
        }

        member.setPrimaryPosition(primaryPosition.trim());
        return squadMemberMapper.updateById(member) > 0 ? 0 : 4;
    }

    @Override
    public Integer updateStatus(Long id, String squadStatus) {
        if (id == null || !StringUtils.hasText(squadStatus)) {
            return 1;
        }

        if (!STATUS_LIST.contains(squadStatus.trim())) {
            return 2;
        }

        SquadMember member = squadMemberMapper.selectById(id);
        if (member == null) {
            return 3;
        }

        member.setSquadStatus(squadStatus.trim());
        return squadMemberMapper.updateById(member) > 0 ? 0 : 4;
    }

    @Override
    public Integer removeMember(Long id) {
        if (id == null) {
            return 1;
        }

        SquadMember member = squadMemberMapper.selectById(id);
        if (member == null) {
            return 2;
        }

        return squadMemberMapper.deleteById(id) > 0 ? 0 : 3;
    }

    private String resolveUserName(User user) {
        if (user == null) return "";
        if (StringUtils.hasText(user.getRealName())) return user.getRealName().trim();
        if (StringUtils.hasText(user.getNickName())) return user.getNickName().trim();
        return user.getEmail();
    }
}
package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.sqa.simplyrugby.common.BaseContext;
import com.sqa.simplyrugby.entity.SquadMember;
import com.sqa.simplyrugby.entity.Team;
import com.sqa.simplyrugby.entity.TeamCoach;
import com.sqa.simplyrugby.entity.User;
import com.sqa.simplyrugby.mapper.SquadMemberMapper;
import com.sqa.simplyrugby.mapper.TeamCoachMapper;
import com.sqa.simplyrugby.mapper.TeamMapper;
import com.sqa.simplyrugby.service.TeamService;
import com.sqa.simplyrugby.service.UserService;
import com.sqa.simplyrugby.vo.TeamCreateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamMapper teamMapper;

    @Autowired
    private TeamCoachMapper teamCoachMapper;

    @Autowired
    private SquadMemberMapper squadMemberMapper;

    @Autowired
    private UserService userService;

    @Override
    public Integer createTeam(TeamCreateRequest request) {
        Long currentUserId = BaseContext.getUserIdThreadLocal();
        if (currentUserId == null || request == null) {
            return 1;
        }

        User currentUser = userService.getById(currentUserId);
        if (currentUser == null) {
            return 1;
        }

        // 这里改成你系统里会员助理真实的 role_code
        if (!"MEMBER_ASSISTANT".equals(currentUser.getRoleCode())) {
            return 2;
        }

        if (!StringUtils.hasText(request.getTeamName())
                || !StringUtils.hasText(request.getSquadType())
                || request.getCoachUserIds() == null
                || request.getCoachUserIds().size() < 2) {
            return 3;
        }

        Long teamId = IdWorker.getId();

        Team team = new Team();
        team.setId(teamId);
        team.setTeamName(request.getTeamName().trim());
        team.setTeamCode(request.getTeamCode());
        team.setSquadType(request.getSquadType().trim());
        team.setStatus(1);
        team.setCreatedBy(currentUserId);
        teamMapper.insert(team);

        for (Long coachUserId : request.getCoachUserIds()) {
            User coach = userService.getById(coachUserId);
            if (coach == null || !"COACH".equals(coach.getRoleCode())) {
                return 4;
            }

            TeamCoach tc = new TeamCoach();
            tc.setId(IdWorker.getId());
            tc.setTeamId(teamId);
            tc.setCoachUserId(coach.getId());
            tc.setCoachName(resolveUserName(coach));
            tc.setCoachEmail(coach.getEmail());
            teamCoachMapper.insert(tc);
        }

        return 0;
    }

    @Override
    public Map<String, Object> getMyTeamInfo() {
        Long userId = BaseContext.getUserIdThreadLocal();
        if (userId == null) {
            return null;
        }

        SquadMember member = squadMemberMapper.selectOne(
                new LambdaQueryWrapper<SquadMember>()
                        .eq(SquadMember::getUserId, userId)
                        .last("limit 1")
        );

        Map<String, Object> map = new HashMap<>();
        if (member == null || member.getTeamId() == null) {
            map.put("hasTeam", false);
            map.put("teamName", "No Team");
            return map;
        }

        map.put("hasTeam", true);
        map.put("teamId", member.getTeamId());
        map.put("teamName", member.getTeamName());
        map.put("squadType", member.getSquadType());
        map.put("primaryPosition", member.getPrimaryPosition());
        return map;
    }

    private String resolveUserName(User user) {
        if (user == null) return "";
        if (StringUtils.hasText(user.getRealName())) return user.getRealName().trim();
        if (StringUtils.hasText(user.getNickName())) return user.getNickName().trim();
        return user.getEmail();
    }
}
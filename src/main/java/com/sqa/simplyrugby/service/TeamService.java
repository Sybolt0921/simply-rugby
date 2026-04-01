package com.sqa.simplyrugby.service;

import com.sqa.simplyrugby.vo.TeamCreateRequest;

import java.util.Map;

public interface TeamService {
    Integer createTeam(TeamCreateRequest request);
    Map<String, Object> getMyTeamInfo();
}
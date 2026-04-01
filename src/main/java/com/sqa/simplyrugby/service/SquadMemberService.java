package com.sqa.simplyrugby.service;

import com.sqa.simplyrugby.entity.SquadMember;
import com.sqa.simplyrugby.vo.SquadAssignRequest;

import java.util.List;

public interface SquadMemberService {
    Integer assignByEmail(SquadAssignRequest request);
    List<SquadMember> listBySquadType(String squadType);
    Integer updatePosition(Long id, String primaryPosition);
    Integer updateStatus(Long id, String squadStatus);
    Integer removeMember(Long id);
}
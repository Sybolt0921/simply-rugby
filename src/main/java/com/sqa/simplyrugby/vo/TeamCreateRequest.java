package com.sqa.simplyrugby.vo;

import lombok.Data;
import java.util.List;

@Data
public class TeamCreateRequest {
    private String teamName;
    private String teamCode;
    private String squadType;
    private List<Long> coachUserIds;
}
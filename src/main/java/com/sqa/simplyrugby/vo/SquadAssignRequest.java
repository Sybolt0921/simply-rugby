package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class SquadAssignRequest {
    private String squadType;
    private String email;
    private String primaryPosition;
}
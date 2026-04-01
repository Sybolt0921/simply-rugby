package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class CoachMatchSelectionItemVO {
    private Long playerUserId;
    private String playerName;
    private String playerEmail;
    private String selectedPosition;
    private String selectionStatus;
}
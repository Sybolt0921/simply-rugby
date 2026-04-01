package com.sqa.simplyrugby.vo;

import lombok.Data;

@Data
public class TrainingAttendanceItemVO {
    private Long playerUserId;
    private String playerName;
    private Integer isPresent;
    private String absenceReason;
}
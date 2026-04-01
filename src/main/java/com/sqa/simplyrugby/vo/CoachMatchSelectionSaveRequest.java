package com.sqa.simplyrugby.vo;

import lombok.Data;

import java.util.List;

@Data
public class CoachMatchSelectionSaveRequest {
    private Long taskId;
    private Long fixtureId;
    private String squadType;
    private List<CoachMatchSelectionItemVO> selectionList;
}
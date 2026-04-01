package com.sqa.simplyrugby.vo;

import lombok.Data;

import java.util.List;

@Data
public class TrainingRecordSaveRequest {
    private String squadType;
    private String trainingDate;
    private String trainingTime;
    private String location;
    private String skillsActivities;
    private String accidentsInjuries;
    private List<TrainingAttendanceItemVO> attendanceList;
}
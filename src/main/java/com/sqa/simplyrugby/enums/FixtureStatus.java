package com.sqa.simplyrugby.enums;

public enum FixtureStatus {
    WAITING_COACH,      // 赛程助理已起草，等待教练选拔阵容
    PENDING_CHAIRMAN,   // 教练已选拔，等待主席审批
    READY_TO_PLAY,      // 主席已批准，等待比赛日
    FINISHED,           // 比赛已结束（记录已录入）
    REJECTED            // 主席驳回
}
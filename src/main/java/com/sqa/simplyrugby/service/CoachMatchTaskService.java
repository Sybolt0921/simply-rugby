package com.sqa.simplyrugby.service;

import com.sqa.simplyrugby.entity.CoachMatchTask;
import com.sqa.simplyrugby.vo.CoachMatchSelectionSaveRequest;

import java.util.List;
import java.util.Map;

public interface CoachMatchTaskService {
    List<CoachMatchTask> getPendingTasks(String squadType);
    Integer submitSelection(CoachMatchSelectionSaveRequest request);
    Map<String, Object> getSelectionDetail(Long taskId);
}
package com.sqa.simplyrugby.service;

import com.sqa.simplyrugby.entity.TrainingRecord;
import com.sqa.simplyrugby.vo.TrainingRecordSaveRequest;

import java.util.List;
import java.util.Map;

public interface TrainingRecordService {
    Integer saveTrainingRecord(TrainingRecordSaveRequest request);
    List<TrainingRecord> getMyTrainingRecords(String squadType);
    Map<String, Object> getTrainingDetail(Long id);
    Integer deleteTrainingRecord(Long id);
}
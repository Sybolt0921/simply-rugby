package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.TrainingRecord;
import com.sqa.simplyrugby.service.TrainingRecordService;
import com.sqa.simplyrugby.vo.TrainingRecordSaveRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/trainingRecord")
public class TrainingRecordController {

    @Autowired
    private TrainingRecordService trainingRecordService;

    @PostMapping("/save")
    public Result<?> save(@RequestBody TrainingRecordSaveRequest request) {
        Integer status = trainingRecordService.saveTrainingRecord(request);
        if (status == 0) {
            return Result.success();
        }
        return fail(getSaveMsg(status));
    }

    @GetMapping("/myList")
    public Result<List<TrainingRecord>> myList(@RequestParam(value = "squadType", required = false) String squadType) {
        return Result.success(trainingRecordService.getMyTrainingRecords(squadType));
    }

    @GetMapping("/detail")
    public Result<?> detail(@RequestParam("id") Long id) {
        Map<String, Object> data = trainingRecordService.getTrainingDetail(id);
        if (data == null) {
            return fail("Training record not found.");
        }
        return Result.success(data);
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam("id") Long id) {
        Integer status = trainingRecordService.deleteTrainingRecord(id);
        if (status == 0) {
            return Result.success();
        }
        return fail(getDeleteMsg(status));
    }

    private Result<?> fail(String msg) {
        Result<Object> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    private String getSaveMsg(Integer status) {
        if (status == 1) return "Current coach not found.";
        if (status == 2) return "Training form fields are incomplete.";
        if (status == 3) return "Attendance list cannot be empty.";
        if (status == 4) return "Absent players must include a reason.";
        return "Training record save failed.";
    }

    private String getDeleteMsg(Integer status) {
        if (status == 1) return "Invalid delete request.";
        if (status == 2) return "Training record does not exist.";
        if (status == 3) return "You cannot delete another coach's record.";
        return "Training record delete failed.";
    }
}
package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.CoachMatchTask;
import com.sqa.simplyrugby.service.CoachMatchTaskService;
import com.sqa.simplyrugby.vo.CoachMatchSelectionSaveRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/coachMatch")
public class CoachMatchTaskController {

    @Autowired
    private CoachMatchTaskService coachMatchTaskService;

    @GetMapping("/pendingList")
    public Result<List<CoachMatchTask>> pendingList(@RequestParam(value = "squadType", required = false) String squadType) {
        return Result.success(coachMatchTaskService.getPendingTasks(squadType));
    }

    @PostMapping("/submitSelection")
    public Result<?> submitSelection(@RequestBody CoachMatchSelectionSaveRequest request) {
        Integer status = coachMatchTaskService.submitSelection(request);
        if (status == 0) return Result.success();
        return fail(getSubmitMsg(status));
    }

    @GetMapping("/selectionDetail")
    public Result<?> selectionDetail(@RequestParam("taskId") Long taskId) {
        Map<String, Object> data = coachMatchTaskService.getSelectionDetail(taskId);
        if (data == null) return fail("Selection detail not found.");
        return Result.success(data);
    }

    private Result<?> fail(String msg) {
        Result<Object> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    private String getSubmitMsg(Integer status) {
        if (status == 1) return "Selection form is incomplete.";
        if (status == 2) return "Match task not found.";
        if (status == 3) return "Player and position are required.";
        if (status == 4) return "Invalid match position.";
        if (status == 5) return "Each position must have at least one player.";
        return "Submit match selection failed.";
    }
}
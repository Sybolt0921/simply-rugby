package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.SquadMember;
import com.sqa.simplyrugby.service.SquadMemberService;
import com.sqa.simplyrugby.vo.SquadAssignRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coachSquad")
public class SquadMemberController {

    @Autowired
    private SquadMemberService squadMemberService;

    @PostMapping("/assignByEmail")
    public Result<?> assignByEmail(@RequestBody SquadAssignRequest request) {
        Integer status = squadMemberService.assignByEmail(request);
        if (status == 0) return Result.success();
        return fail(getAssignMsg(status));
    }

    @GetMapping("/list")
    public Result<List<SquadMember>> list(@RequestParam("squadType") String squadType) {
        return Result.success(squadMemberService.listBySquadType(squadType));
    }

    @PostMapping("/updatePosition")
    public Result<?> updatePosition(@RequestParam("id") Long id,
                                    @RequestParam("primaryPosition") String primaryPosition) {
        Integer status = squadMemberService.updatePosition(id, primaryPosition);
        if (status == 0) return Result.success();
        return fail("Position update failed.");
    }

    @PostMapping("/updateStatus")
    public Result<?> updateStatus(@RequestParam("id") Long id,
                                  @RequestParam("squadStatus") String squadStatus) {
        Integer status = squadMemberService.updateStatus(id, squadStatus);
        if (status == 0) return Result.success();
        return fail("Squad status update failed.");
    }

    @PostMapping("/remove")
    public Result<?> remove(@RequestParam("id") Long id) {
        Integer status = squadMemberService.removeMember(id);
        if (status == 0) return Result.success();
        return fail("Remove squad member failed.");
    }

    private Result<?> fail(String msg) {
        Result<Object> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    private String getAssignMsg(Integer status) {
        if (status == 1) return "Current coach not found.";
        if (status == 2) return "Email, squad type, and position are required.";
        if (status == 3) return "Invalid position.";
        if (status == 4) return "This email does not exist in the system.";
        if (status == 5) return "Only senior players can be added to the Senior squad.";
        if (status == 6) return "Only junior players can be added to the Junior squad.";
        if (status == 7) return "This player is already in the squad.";
        return "Add squad member failed.";
    }
}
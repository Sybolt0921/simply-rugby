package com.sqa.simplyrugby.controller;

import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.service.TeamService;
import com.sqa.simplyrugby.vo.TeamCreateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/team")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping("/create")
    public Result<?> create(@RequestBody TeamCreateRequest request) {
        Integer status = teamService.createTeam(request);
        if (status == 0) return Result.success();

        Result<Object> result = new Result<>();
        result.setCode(500);
        if (status == 2) {
            result.setMsg("Only member assistants can create teams.");
        } else if (status == 3) {
            result.setMsg("A team must have at least two coaches.");
        } else if (status == 4) {
            result.setMsg("Selected coach list is invalid.");
        } else {
            result.setMsg("Create team failed.");
        }
        return result;
    }

    @GetMapping("/myTeamInfo")
    public Result<?> myTeamInfo() {
        return Result.success(teamService.getMyTeamInfo());
    }
}
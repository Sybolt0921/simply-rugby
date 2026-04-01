package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.TeamStanding;
import com.sqa.simplyrugby.service.TeamStandingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teamStanding")
public class TeamStandingController {

    @Autowired
    private TeamStandingService teamStandingService;

    @PostMapping("/add")
    public Result<?> add(@RequestBody TeamStanding teamStanding) {
        Integer status = teamStandingService.addStanding(teamStanding);
        return status == 0 ? Result.success() : Result.failed("Add standing failed");
    }

    @PostMapping("/update")
    public Result<?> update(@RequestBody TeamStanding teamStanding) {
        Integer status = teamStandingService.updateStanding(teamStanding);
        return status == 0 ? Result.success() : Result.failed("Update standing failed");
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        Integer status = teamStandingService.deleteStanding(id);
        return status == 0 ? Result.success() : Result.failed("Delete standing failed");
    }

    @GetMapping("/getList")
    public Result<List<TeamStanding>> getList(@RequestParam(required = false) String season) {
        return Result.success(teamStandingService.getList(season));
    }

    @GetMapping("/page")
    public Result<IPage<TeamStanding>> page(
            @RequestParam(required = false) Integer pageNum,
            @RequestParam(required = false) Integer pageSize,
            @RequestParam(required = false) String season) {
        return Result.success(teamStandingService.getPage(pageNum, pageSize, season));
    }
}
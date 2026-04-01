package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.PlayerStats;
import com.sqa.simplyrugby.service.PlayerStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playerStats")
public class PlayerStatsController {

    @Autowired
    private PlayerStatsService playerStatsService;

    @PostMapping("/add")
    public Result<?> add(@RequestBody PlayerStats playerStats) {
        Integer status = playerStatsService.addStats(playerStats);
        return status == 0 ? Result.success() : Result.failed("Add player stats failed");
    }

    @PostMapping("/update")
    public Result<?> update(@RequestBody PlayerStats playerStats) {
        Integer status = playerStatsService.updateStats(playerStats);
        return status == 0 ? Result.success() : Result.failed("Update player stats failed");
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        Integer status = playerStatsService.deleteStats(id);
        return status == 0 ? Result.success() : Result.failed("Delete player stats failed");
    }

    @GetMapping("/getList")
    public Result<List<PlayerStats>> getList(@RequestParam(required = false) String season) {
        return Result.success(playerStatsService.getList(season));
    }

    @GetMapping("/page")
    public Result<IPage<PlayerStats>> page(
            @RequestParam(required = false) Integer pageNum,
            @RequestParam(required = false) Integer pageSize,
            @RequestParam(required = false) String season) {
        return Result.success(playerStatsService.getPage(pageNum, pageSize, season));
    }

    @GetMapping("/topPoints")
    public Result<List<PlayerStats>> topPoints(@RequestParam(required = false) String season) {
        return Result.success(playerStatsService.getTopPoints(season));
    }

    @GetMapping("/topTries")
    public Result<List<PlayerStats>> topTries(@RequestParam(required = false) String season) {
        return Result.success(playerStatsService.getTopTries(season));
    }

    @GetMapping("/topTackles")
    public Result<List<PlayerStats>> topTackles(@RequestParam(required = false) String season) {
        return Result.success(playerStatsService.getTopTackles(season));
    }
}
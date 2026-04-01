package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.PlayerStats;

import java.util.List;

public interface PlayerStatsService extends IService<PlayerStats> {

    Integer addStats(PlayerStats playerStats);

    Integer updateStats(PlayerStats playerStats);

    Integer deleteStats(Long id);

    List<PlayerStats> getList(String season);

    IPage<PlayerStats> getPage(Integer pageNum, Integer pageSize, String season);

    List<PlayerStats> getTopPoints(String season);

    List<PlayerStats> getTopTries(String season);

    List<PlayerStats> getTopTackles(String season);
}
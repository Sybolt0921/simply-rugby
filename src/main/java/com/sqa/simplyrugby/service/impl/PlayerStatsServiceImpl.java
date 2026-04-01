package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.PlayerStats;
import com.sqa.simplyrugby.mapper.PlayerStatsMapper;
import com.sqa.simplyrugby.service.PlayerStatsService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PlayerStatsServiceImpl extends ServiceImpl<PlayerStatsMapper, PlayerStats> implements PlayerStatsService {

    @Override
    public Integer addStats(PlayerStats playerStats) {
        if (playerStats == null || !StringUtils.hasText(playerStats.getPlayerName())) {
            return 1;
        }
        return this.save(playerStats) ? 0 : 2;
    }

    @Override
    public Integer updateStats(PlayerStats playerStats) {
        if (playerStats == null || playerStats.getId() == null) {
            return 1;
        }
        return this.updateById(playerStats) ? 0 : 2;
    }

    @Override
    public Integer deleteStats(Long id) {
        if (id == null) {
            return 1;
        }
        return this.removeById(id) ? 0 : 2;
    }

    @Override
    public List<PlayerStats> getList(String season) {
        LambdaQueryWrapper<PlayerStats> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(PlayerStats::getSeason, season);
        }
        wrapper.orderByDesc(PlayerStats::getPoints);
        return this.list(wrapper);
    }

    @Override
    public IPage<PlayerStats> getPage(Integer pageNum, Integer pageSize, String season) {
        int current = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;

        Page<PlayerStats> page = new Page<>(current, size);
        LambdaQueryWrapper<PlayerStats> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(PlayerStats::getSeason, season);
        }
        wrapper.orderByDesc(PlayerStats::getPoints);
        return this.page(page, wrapper);
    }

    @Override
    public List<PlayerStats> getTopPoints(String season) {
        LambdaQueryWrapper<PlayerStats> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(PlayerStats::getSeason, season);
        }
        wrapper.orderByDesc(PlayerStats::getPoints).last("limit 10");
        return this.list(wrapper);
    }

    @Override
    public List<PlayerStats> getTopTries(String season) {
        LambdaQueryWrapper<PlayerStats> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(PlayerStats::getSeason, season);
        }
        wrapper.orderByDesc(PlayerStats::getTries).last("limit 10");
        return this.list(wrapper);
    }

    @Override
    public List<PlayerStats> getTopTackles(String season) {
        LambdaQueryWrapper<PlayerStats> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(PlayerStats::getSeason, season);
        }
        wrapper.orderByDesc(PlayerStats::getTackles).last("limit 10");
        return this.list(wrapper);
    }
}
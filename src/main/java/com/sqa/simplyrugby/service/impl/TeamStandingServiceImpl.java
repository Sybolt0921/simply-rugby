package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.TeamStanding;
import com.sqa.simplyrugby.mapper.TeamStandingMapper;
import com.sqa.simplyrugby.service.TeamStandingService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class TeamStandingServiceImpl extends ServiceImpl<TeamStandingMapper, TeamStanding> implements TeamStandingService {

    @Override
    public Integer addStanding(TeamStanding teamStanding) {
        if (teamStanding == null || !StringUtils.hasText(teamStanding.getTeamName())) {
            return 1;
        }
        return this.save(teamStanding) ? 0 : 2;
    }

    @Override
    public Integer updateStanding(TeamStanding teamStanding) {
        if (teamStanding == null || teamStanding.getId() == null) {
            return 1;
        }
        return this.updateById(teamStanding) ? 0 : 2;
    }

    @Override
    public Integer deleteStanding(Long id) {
        if (id == null) {
            return 1;
        }
        return this.removeById(id) ? 0 : 2;
    }

    @Override
    public List<TeamStanding> getList(String season) {
        LambdaQueryWrapper<TeamStanding> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(TeamStanding::getSeason, season);
        }
        wrapper.orderByAsc(TeamStanding::getRankNo).orderByDesc(TeamStanding::getPoints);
        return this.list(wrapper);
    }

    @Override
    public IPage<TeamStanding> getPage(Integer pageNum, Integer pageSize, String season) {
        int current = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;

        Page<TeamStanding> page = new Page<>(current, size);
        LambdaQueryWrapper<TeamStanding> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(season)) {
            wrapper.eq(TeamStanding::getSeason, season);
        }
        wrapper.orderByAsc(TeamStanding::getRankNo).orderByDesc(TeamStanding::getPoints);
        return this.page(page, wrapper);
    }
}
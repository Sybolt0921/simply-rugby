package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.TeamStanding;

import java.util.List;

public interface TeamStandingService extends IService<TeamStanding> {

    Integer addStanding(TeamStanding teamStanding);

    Integer updateStanding(TeamStanding teamStanding);

    Integer deleteStanding(Long id);

    List<TeamStanding> getList(String season);

    IPage<TeamStanding> getPage(Integer pageNum, Integer pageSize, String season);
}
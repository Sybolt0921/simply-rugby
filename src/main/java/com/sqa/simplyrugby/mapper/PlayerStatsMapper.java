package com.sqa.simplyrugby.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqa.simplyrugby.entity.PlayerStats;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PlayerStatsMapper extends BaseMapper<PlayerStats> {
}
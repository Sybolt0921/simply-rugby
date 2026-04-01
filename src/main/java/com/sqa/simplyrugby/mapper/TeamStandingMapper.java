package com.sqa.simplyrugby.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqa.simplyrugby.entity.TeamStanding;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TeamStandingMapper extends BaseMapper<TeamStanding> {
}
package com.sqa.simplyrugby.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqa.simplyrugby.entity.SquadMember;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SquadMemberMapper extends BaseMapper<SquadMember> {
}
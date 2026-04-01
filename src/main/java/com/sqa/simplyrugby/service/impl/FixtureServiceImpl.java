package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.Fixture;
import com.sqa.simplyrugby.mapper.FixtureMapper;
import com.sqa.simplyrugby.service.FixtureService;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class FixtureServiceImpl extends ServiceImpl<FixtureMapper, Fixture> implements FixtureService {

    @Override
    public Fixture getNextFixture() {
        return this.getOne(new LambdaQueryWrapper<Fixture>()
                .ge(Fixture::getMatchDate, new Date())
                .orderByAsc(Fixture::getMatchDate)
                .last("limit 1"));
    }
}
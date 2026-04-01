package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.Fixture;

public interface FixtureService extends IService<Fixture> {
    Fixture getNextFixture();
}
package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.Banner;
import com.sqa.simplyrugby.mapper.BannerMapper;
import com.sqa.simplyrugby.service.BannerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    @Override
    public Integer addBanner(Banner banner) {
        boolean flag = this.save(banner);
        if (flag) {
            return 0;
        }
        return 1;
    }

    @Override
    public Integer updateBanner(Banner banner) {
        boolean flag = this.updateById(banner);
        if (flag) {
            return 0;
        }
        return 1;
    }

    @Override
    public Integer deleteBanner(Long id) {
        boolean flag = this.removeById(id);
        if (flag) {
            return 0;
        }
        return 1;
    }

    @Override
    public Banner getBannerById(Long id) {
        return this.getById(id);
    }

    @Override
    public List<Banner> getAllBanner() {
        QueryWrapper<Banner> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("sort");
        return this.list(queryWrapper);
    }

    @Override
    public IPage<Banner> getBannersPage(Integer pageNum, Integer pageSize, String keyWords) {
        int current = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;

        Page<Banner> page = new Page<>(current, size);
        QueryWrapper<Banner> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("sort");
        return this.page(page, queryWrapper);
    }
}
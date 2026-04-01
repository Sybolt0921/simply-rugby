package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.Banner;

import java.util.List;

public interface BannerService extends IService<Banner> {

    Integer addBanner(Banner banner);

    Integer updateBanner(Banner banner);

    Integer deleteBanner(Long id);

    Banner getBannerById(Long id);

    List<Banner> getAllBanner();

    IPage<Banner> getBannersPage(Integer pageNum, Integer pageSize, String keyWords);
}
package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.Banner;
import com.sqa.simplyrugby.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/banner")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    @PostMapping("/add")
    @ResponseBody
    public Result<Banner> addBanner(Banner banner) {
        Integer status = bannerService.addBanner(banner);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Banner> updateBanner(Banner banner) {
        Integer status = bannerService.updateBanner(banner);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/delete")
    @ResponseBody
    public Result<Banner> deleteBanner(Long id) {
        Integer status = bannerService.deleteBanner(id);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @GetMapping("/getDetail")
    @ResponseBody
    public Result<Banner> getBannerById(Long id) {
        Banner banner = bannerService.getBannerById(id);
        return Result.success(banner);
    }

    @GetMapping("/getList")
    @ResponseBody
    public Result<List<Banner>> getList() {
        List<Banner> list = bannerService.getAllBanner();
        return Result.success(list);
    }

    @GetMapping("/page")
    @ResponseBody
    public Result<IPage<Banner>> page(Integer pageNum, Integer pageSize, String keyWords) {
        IPage<Banner> page = bannerService.getBannersPage(pageNum, pageSize, keyWords);
        return Result.success(page);
    }
}
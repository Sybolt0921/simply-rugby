package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.News;
import com.sqa.simplyrugby.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @PostMapping("/add")
    public Result<?> add(@RequestBody News news) {
        Integer status = newsService.addNews(news);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed("Add news failed");
    }

    @PostMapping("/update")
    public Result<?> update(@RequestBody News news) {
        Integer status = newsService.updateNews(news);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed("Update news failed");
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        Integer status = newsService.deleteNews(id);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed("Delete news failed");
    }

    @GetMapping("/getDetail")
    public Result<News> getDetail(@RequestParam Long id) {
        return Result.success(newsService.getNewsById(id));
    }

    @GetMapping("/getList")
    public Result<List<News>> getList() {
        return Result.success(newsService.getPublishedList());
    }

    @GetMapping("/page")
    public Result<IPage<News>> page(
            @RequestParam(required = false) Integer pageNum,
            @RequestParam(required = false) Integer pageSize,
            @RequestParam(required = false) String keyWords) {
        return Result.success(newsService.getNewsPage(pageNum, pageSize, keyWords));
    }
}
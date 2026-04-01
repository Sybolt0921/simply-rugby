package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.News;

import java.util.List;

public interface NewsService extends IService<News> {

    Integer addNews(News news);

    Integer updateNews(News news);

    Integer deleteNews(Long id);

    News getNewsById(Long id);

    List<News> getPublishedList();

    IPage<News> getNewsPage(Integer pageNum, Integer pageSize, String keyWords);
}
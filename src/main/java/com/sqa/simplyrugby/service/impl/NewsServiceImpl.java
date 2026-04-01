package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.News;
import com.sqa.simplyrugby.mapper.NewsMapper;
import com.sqa.simplyrugby.service.NewsService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;

@Service
public class NewsServiceImpl extends ServiceImpl<NewsMapper, News> implements NewsService {

    @Override
    public Integer addNews(News news) {
        if (news == null || !StringUtils.hasText(news.getTitle())) {
            return 1;
        }
        if (news.getStatus() == null) {
            news.setStatus(1);
        }
        if (news.getPublishTime() == null) {
            news.setPublishTime(new Date());
        }
        return this.save(news) ? 0 : 2;
    }

    @Override
    public Integer updateNews(News news) {
        if (news == null || news.getId() == null) {
            return 1;
        }
        return this.updateById(news) ? 0 : 2;
    }

    @Override
    public Integer deleteNews(Long id) {
        if (id == null) {
            return 1;
        }
        return this.removeById(id) ? 0 : 2;
    }

    @Override
    public News getNewsById(Long id) {
        return this.getById(id);
    }

    @Override
    public List<News> getPublishedList() {
        return this.list(new LambdaQueryWrapper<News>()
                .eq(News::getStatus, 1)
                .orderByDesc(News::getPublishTime));
    }

    @Override
    public IPage<News> getNewsPage(Integer pageNum, Integer pageSize, String keyWords) {
        int current = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;

        Page<News> page = new Page<>(current, size);
        LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyWords)) {
            wrapper.like(News::getTitle, keyWords)
                    .or()
                    .like(News::getSummary, keyWords)
                    .or()
                    .like(News::getType, keyWords);
        }

        wrapper.orderByDesc(News::getPublishTime);
        return this.page(page, wrapper);
    }
}
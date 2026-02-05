package com.ChIoe.service.impl;

import com.ChIoe.entity.News;
import com.ChIoe.mapper.NewsMapper;
import com.ChIoe.service.INewsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 新闻表 服务实现类
 * </p>
 *
 * @author ChIoe
 * @since 2026-02-03
 */
@Service
public class NewsServiceImpl extends ServiceImpl<NewsMapper, News> implements INewsService {

}

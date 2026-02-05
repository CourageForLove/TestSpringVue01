package com.ChIoe.mapper;

import com.ChIoe.entity.News;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 新闻表 Mapper 接口
 * </p>
 *
 * @author ChIoe
 * @since 2026-02-03
 */
@Mapper
public interface NewsMapper extends BaseMapper<News> {

}

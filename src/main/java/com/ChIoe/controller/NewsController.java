package com.ChIoe.controller;

import com.ChIoe.entity.News;
import com.ChIoe.service.INewsService;
import com.ChIoe.service.impl.NewsServiceImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 新闻表 前端控制器
 * </p>
 *
 * @author ChIoe
 * @since 2026-02-03
 */
@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private INewsService newsService;

//    @GetMapping("/list/{page}/{size}")
//    public Page<News> list(@PathVariable("page") Integer page,@PathVariable("size") Integer size){
//        //mybatis-plus实现了分页功能，但是要加一个配置类
//        Page<News> queryPage = new Page<>(page,size);
//        Page<News> resultPage = this.newsService.page(queryPage);
//        return newsService.page(queryPage);
//    }
    /**
     * 分页查询新闻列表接口
     *
     * URL示例: GET /news/list/2/10
     *      page = 2   -> 当前页码
     *      size = 10  -> 每页显示的记录数
     *
     * @param page 当前页码，由前端路径变量传入
     * @param size 每页记录数，由前端路径变量传入
     * @return Map<String,Object> 返回分页结果
     *         "total" -> 总记录数，用于前端计算总页数
     *         "list"  -> 当前页数据列表，用于表格渲染
     */
    @GetMapping("/list/{page}/{size}")
    public Map<String,Object> list(@PathVariable("page") Integer page,
                                   @PathVariable("size") Integer size) {
        // 创建 Page 对象，指定当前页码和每页条数
        Page<News> queryPage = new Page<>(page, size);

        // 调用 Service 层的 page 方法，执行分页查询
        Page<News> resultPage = this.newsService.page(queryPage);

        // 封装返回结果
        Map<String,Object> map = new HashMap<>();
        map.put("total", resultPage.getTotal());       // 总记录数
        map.put("list", resultPage.getRecords());      // 当前页数据列表

        // 返回给前端
        return map;
    }

    //添加操作
    @PostMapping("/add")
    public String add(@RequestBody News news){
        //RequestBody注解的作用是前端返回的数据是json格式
        // 该注解的作用是把json数据映射成为news对象
        news.setCreateTime(new Date());
        if(this.newsService.save(news)){
            return "success";
        }else {
            return "error";
        }
    }
    @GetMapping("/get/{id}")
    public News get(@PathVariable("id") Integer id){
        return this.newsService.getById(id);
    }
    @PostMapping("/update")
    public String update(@RequestBody News news){
        if(this.newsService.updateById(news)){
            return "success";
        }else {
            return "error";
        }
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id){
        if(this.newsService.removeById(id))
            return "success";
        else
            return "error";

    }

    @GetMapping("/Test")
    public List<News> list(){
        return this.newsService.list();
    }
}

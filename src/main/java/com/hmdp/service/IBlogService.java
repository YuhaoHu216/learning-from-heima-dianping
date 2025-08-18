package com.hmdp.service;

import com.hmdp.dto.Result;
import com.hmdp.entity.Blog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IBlogService extends IService<Blog> {

    // 查询单个笔记
    Result queryBlogById(Long id);

    // 查热点笔记
    Result queryHotBlog(Integer current);

    // 点赞功能
    Result likeBlog(Long id);

    // 查询点赞列表
    Result queryBlogLikes(Long id);

    // 新增笔记
    Result saveBlog(Blog blog);

    // 查询已关注用户的笔记
    Result queryBlogOfFollow(Long max, Integer offset);
}

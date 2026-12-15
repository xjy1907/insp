package com.jiubaiji.insp.app.controller;

import com.jiubaiji.insp.app.domain.BlogInfoVo;
import com.jiubaiji.insp.app.domain.BlogListFeedVo;
import com.jiubaiji.insp.app.domain.BlogListVo;
import com.jiubaiji.insp.entity.Blog;
import com.jiubaiji.insp.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

@RestController
public class BlogController {
    @Autowired
    private BlogService blogService;

    @RequestMapping("/blog/info")
    public BlogInfoVo blogInfo(@RequestParam("blogId") Long blogId) {
        Blog blog = blogService.getById(blogId);
        List<String> imgList = Arrays.asList(blog.getCoverImages().split("\\$"));
        BlogInfoVo blogInfoVo = new BlogInfoVo()
                .setCoverImages(imgList)
                .setContent(blog.getContent())
                .setSourceUrl(blog.getSourceUrl());

        return blogInfoVo;
    }

    /**
     * 列表接口 /blog/list
     * 返回 BlogListFeedVo 两层VO对象，严格匹配接口文档
     */
    @RequestMapping("/blog/list")
    public BlogListFeedVo blogList() {
        List<Blog> blogEntityList = blogService.getAll();
        List<BlogListVo> itemVoList = new ArrayList<>();

        for (Blog blog : blogEntityList) {
            BlogListVo itemVo = new BlogListVo();
            String[] allImgArr = blog.getCoverImages().split("\\$");
            // 只取第一张，包装成 List
            itemVo.setWallImage(allImgArr[0])
                    .setContent(blog.getContent())
                    .setBlogId(blog.getId());

            itemVoList.add(itemVo);
        }

        BlogListFeedVo feedVo = new BlogListFeedVo();
        feedVo.setList(itemVoList);
        return feedVo;
    }

}


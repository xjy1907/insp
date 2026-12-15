package com.jiubaiji.insp.console.controller;


import com.jiubaiji.insp.entity.Blog;
import com.jiubaiji.insp.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BlogController {
    @Autowired
    private BlogService blogService;


    @RequestMapping("/blog/create")
    public String create(@RequestParam("coverImages") String coverImages,
                         @RequestParam("content") String content,
                         @RequestParam("sourceUrl") String sourceUrl) {
        return 1 == blogService.create(coverImages, content, sourceUrl) ? "成功" : "失败";
    }


    @RequestMapping("/blog/update")
    public String update(@RequestParam("blogId") Long blogId,
                         @RequestParam("coverImages") String coverImages,
                         @RequestParam("content") String content,
                         @RequestParam("sourceUrl") String sourceUrl) {
        return 1 == blogService.update(blogId, coverImages, content, sourceUrl) ? "成功" : "失败";
    }


    @RequestMapping("/blog/delete")
    public String delete2(@RequestParam("blogId") Long blogId) {
        return 1 == blogService.delete(blogId) ? "成功" : "失败";
    }

}
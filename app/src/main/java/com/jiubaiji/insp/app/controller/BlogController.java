package com.jiubaiji.insp.app.controller;

import com.jiubaiji.insp.app.domain.BlogInfoVo;
import com.jiubaiji.insp.app.domain.BlogListFeedVo;
import com.jiubaiji.insp.app.domain.BlogListVo;
import com.jiubaiji.insp.module.entity.Blog;
import com.jiubaiji.insp.module.service.BlogService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BlogController {
  @Autowired private BlogService blogService;

  @RequestMapping("/blog/info")
  public BlogInfoVo blogInfo(@RequestParam("blogId") Long blogId) {
    Blog blog = blogService.getById(blogId);
    List<String> imgList = Arrays.asList(blog.getCoverImages().split("\\$"));
    BlogInfoVo blogInfoVo =
        new BlogInfoVo()
            .setCoverImages(imgList)
            .setContent(blog.getContent())
            .setSourceUrl(blog.getSourceUrl());
    return blogInfoVo;
  }

  /**
   * C端瀑布流分页，不查总数，一次请求一次SQL
   *
   * @param page 页码，从 1 开始
   * @param keyword 可选，文案模糊搜索
   */
  @RequestMapping("/blog/list")
  public BlogListFeedVo blogList(
      @RequestParam("page") Integer page,
      @RequestParam(value = "keyword", required = false) String keyword) {
    int pageSize = 8;
    List<Blog> blogEntityList = blogService.getPageList(page, pageSize, keyword);

    List<BlogListVo> itemVoList = new ArrayList<>();
    for (Blog blog : blogEntityList) {
      BlogListVo itemVo = new BlogListVo();
      String[] allImgArr = blog.getCoverImages().split("\\$");
      itemVo.setWallImage(allImgArr[0]).setContent(blog.getContent()).setBlogId(blog.getId());
      itemVoList.add(itemVo);
    }

    // 核心规则：返回条数 < pageSize → isEnd=true
    boolean isEnd = blogEntityList.size() < pageSize;
    BlogListFeedVo feedVo = new BlogListFeedVo();
    feedVo.setBlogList(itemVoList);
    feedVo.setIsEnd(isEnd);
    return feedVo;
  }

  /** 专门用于测试全局异常捕获，测试完成请删除此接口，禁止提交代码 */
  @RequestMapping("/blog/testGlobalException")
  public String testGlobalException() {
    String str = null;
    // 手动制造空指针NPE，没有try‑catch，会进入全局异常处理器
    str.length();
    return "ok";
  }
}

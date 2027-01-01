package com.jiubaiji.insp.console.controller;

import com.jiubaiji.insp.console.domain.BlogInfoVo;
import com.jiubaiji.insp.console.domain.BlogListFeedVo;
import com.jiubaiji.insp.console.domain.BlogListVo;
import com.jiubaiji.insp.module.entity.Blog;
import com.jiubaiji.insp.module.service.BlogService;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BlogController {
  // 时间格式化器，文档要求 yyyy‑MM‑dd HH:mm:ss
  private static final DateTimeFormatter FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
  @Autowired private BlogService blogService;

  /** 列表接口 /blog/list 返回 BlogListFeedVo 两层VO对象，严格匹配接口文档 请求参数 page 当前页码；pageSize后端控制，前端不传（后控前模式） */
  @RequestMapping("/blog/list")
  public BlogListFeedVo blogList(
      @RequestParam("page") Integer page,
      @RequestParam(value = "keyword", required = false) String keyword) {
    BlogListFeedVo feedVo = new BlogListFeedVo();
    // pageSize取Vo默认值=3
    Integer pageSize = feedVo.getPageSize();

    // 调用service分页查询，不再查询全部
    List<Blog> blogEntityList = blogService.getPageList(page, pageSize, keyword);
    // 查询总记录数
    Long total = blogService.getTotal(keyword);

    List<BlogListVo> itemVoList = new ArrayList<>();
    for (Blog blog : blogEntityList) {
      BlogListVo itemVo = new BlogListVo();
      String[] allImgArr = blog.getCoverImages().split("\\$");
      // 只取第一张，包装成 List
      itemVo.setWallImage(allImgArr[0]).setContent(blog.getContent()).setBlogId(blog.getId());
      itemVoList.add(itemVo);
    }

    feedVo.setBlogList(itemVoList);
    feedVo.setTotal(total);
    // pageSize已经有默认值3，可以不用set
    return feedVo;
  }

  @RequestMapping("/blog/info")
  public BlogInfoVo blogInfo(@RequestParam("blogId") Long blogId) {
    Blog blog = blogService.getById(blogId);
    List<String> imgList = Arrays.asList(blog.getCoverImages().split("\\$"));

    // 课件要求：int * 1000L 转为 long，防止溢出
    long createMilli = blog.getCreateTime() * 1000L;
    long updateMilli = blog.getUpdateTime() * 1000L;

    LocalDateTime createDt =
        LocalDateTime.ofInstant(Instant.ofEpochMilli(createMilli), ZoneId.systemDefault());
    LocalDateTime updateDt =
        LocalDateTime.ofInstant(Instant.ofEpochMilli(updateMilli), ZoneId.systemDefault());
    String createTimeStr = FORMATTER.format(createDt);
    String updateTimeStr = FORMATTER.format(updateDt);

    BlogInfoVo blogInfoVo =
        new BlogInfoVo()
            .setCoverImages(imgList)
            .setContent(blog.getContent())
            .setSourceUrl(blog.getSourceUrl())
            .setCreateTime(createTimeStr)
            .setUpdateTime(updateTimeStr);
    return blogInfoVo;
  }

  @RequestMapping("/blog/create")
  public String create(
      @RequestParam("coverImages") String coverImages,
      @RequestParam("content") String content,
      @RequestParam("sourceUrl") String sourceUrl) {
    try {
      Long newId = blogService.edit(null, coverImages, content, sourceUrl);
      return newId != null ? "自增id是：" + newId : "新增失败";
    } catch (RuntimeException e) {
      String msg = e.getMessage();
      if ("coverImages cannot be blank".equals(msg)) {
        return "coverImages不能为空";
      } else if ("sourceUrl cannot be blank".equals(msg)) {
        return "sourceUrl不能为空";
      }
      return "新增失败";
    }
  }

  @RequestMapping("/blog/update")
  public String update(
      @RequestParam("blogId") Long blogId,
      @RequestParam("coverImages") String coverImages,
      @RequestParam("content") String content,
      @RequestParam("sourceUrl") String sourceUrl) {
    try {
      Long resultId = blogService.edit(blogId, coverImages, content, sourceUrl);
      return resultId != null ? "修改成功，id：" + resultId : "更新失败";
    } catch (RuntimeException e) {
      String msg = e.getMessage();
      if ("blog not found".equals(msg)) {
        return "id不存在";
      } else if ("coverImages cannot be blank".equals(msg)) {
        return "coverImages不能为空";
      } else if ("sourceUrl cannot be blank".equals(msg)) {
        return "sourceUrl不能为空";
      }
      return "更新失败";
    }
  }

  @RequestMapping("/blog/delete")
  public String delete2(@RequestParam("blogId") Long blogId) {
    return 1 == blogService.delete(blogId) ? "成功" : "失败";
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

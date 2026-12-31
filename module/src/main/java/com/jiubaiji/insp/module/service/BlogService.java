package com.jiubaiji.insp.module.service;

import com.jiubaiji.insp.module.entity.Blog;
import com.jiubaiji.insp.module.mapper.BlogMapper;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BlogService {
  @Autowired private BlogMapper blogMapper;

  /** 根据id查询详情 */
  public Blog getById(Long id) {
    return blogMapper.getById(id);
  }

  /** 查询全部未删除列表 */
  public List<Blog> getAll() {
    return blogMapper.getAll();
  }

  // ============后台分页查询============
  public List<Blog> getPageList(Integer page, Integer pageSize, String keyword) {
    // offset = (page-1)*pageSize
    int offset = (page - 1) * pageSize;
    return blogMapper.getPageList(offset, pageSize, keyword);
  }

  // ============获取总条数============
  public Long getTotal(String keyword) {
    return blogMapper.getTotal(keyword);
  }

  /** 合并新增+更新：edit id == null → 新增 id != null → 更新 入参：edit(id,coverImages,content,sourceUrl) */
  public Long edit(Long id, String coverImages, String content, String sourceUrl) {
    // 参数校验：仅校验 coverImages、sourceUrl
    if (coverImages == null || coverImages.isBlank()) {
      throw new RuntimeException("coverImages cannot be blank");
    }
    if (sourceUrl == null || sourceUrl.isBlank()) {
      throw new RuntimeException("sourceUrl cannot be blank");
    }

    int now = Math.toIntExact(System.currentTimeMillis() / 1000);
    Blog blog = new Blog();
    blog.setCoverImages(coverImages);
    blog.setContent(content);
    blog.setSourceUrl(sourceUrl);

    if (id == null) {
      // 新增
      blog.setCreateTime(now);
      blog.setUpdateTime(now);
      blog.setIsDeleted(0);
      int row = blogMapper.insert(blog);
      if (row > 0) {
        return blog.getId();
      }
      return null;
    } else {
      // 更新：校验id是否存在
      Blog existBlog = blogMapper.getById(id);
      if (existBlog == null) {
        throw new RuntimeException("blog not found");
      }
      blog.setId(id);
      blog.setUpdateTime(now);
      int row = blogMapper.update(blog);
      return row > 0 ? id : null;
    }
  }

  /** 软删除 */
  public int delete(Long id) {
    return blogMapper.delete(id, Math.toIntExact(System.currentTimeMillis() / 1000));
  }
}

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

  // ============新增：后台分页查询============
  public List<Blog> getPageList(Integer page, Integer pageSize) {
    // offset = (page-1)*pageSize
    int offset = (page - 1) * pageSize;
    return blogMapper.getPageList(offset, pageSize);
    // return blogMapper.selectPage(offset, pageSize);
  }

  // ============新增：获取总条数============
  public Long getTotal() {
    return blogMapper.getTotal();
    // return blogMapper.selectTotal();
  }

  /**
   * 新增激励素材Blog
   *
   * @param coverImages 拼接好$的图片字符串
   * @param content 激励文案
   * @param sourceUrl 来源短链接
   * @return 新增成功的自增id，失败返回null
   */
  public Long create(String coverImages, String content, String sourceUrl) {
    Blog blog = new Blog();
    blog.setCoverImages(coverImages);
    blog.setContent(content);
    blog.setSourceUrl(sourceUrl);
    int now = Math.toIntExact(System.currentTimeMillis() / 1000);
    blog.setCreateTime(now);
    blog.setUpdateTime(now);
    blog.setIsDeleted(0);

    int row = blogMapper.insert(blog);
    if (row > 0) {
      // 插入成功，返回回填好的自增id
      return blog.getId();
    }
    return null;
  }

  /** 修改Blog */
  public int update(Long id, String coverImages, String content, String sourceUrl) {
    Blog blog = new Blog();
    blog.setId(id);
    blog.setCoverImages(coverImages);
    blog.setContent(content);
    blog.setSourceUrl(sourceUrl);
    blog.setUpdateTime(Math.toIntExact(System.currentTimeMillis() / 1000));
    return blogMapper.update(blog);
  }

  /** 软删除 */
  public int delete(Long id) {
    return blogMapper.delete(id, Math.toIntExact(System.currentTimeMillis() / 1000));
  }
}

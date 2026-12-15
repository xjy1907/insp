package com.jiubaiji.insp.service;

import com.jiubaiji.insp.entity.Blog;
import com.jiubaiji.insp.mapper.BlogMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    @Autowired
    private BlogMapper blogMapper;

    /**
     * 根据id查询详情
     */
    public Blog getById(Long id) {
        return blogMapper.getById(id);
    }

    /**
     * 查询全部未删除列表
     */
    public List<Blog> getAll() {
        return blogMapper.getAll();
    }

    /**
     * 新增激励素材Blog
     *
     * @param coverImages 拼接好$的图片字符串
     * @param content     激励文案
     * @param sourceUrl   来源短链接
     * @return 影响行数
     */
    public int create(String coverImages, String content, String sourceUrl) {
        Blog blog = new Blog();
        blog.setCoverImages(coverImages);
        blog.setContent(content);
        blog.setSourceUrl(sourceUrl);
        long now = System.currentTimeMillis() / 1000;
        blog.setCreateTime(now);
        blog.setUpdateTime(now);
        blog.setIsDeleted(0);
        return blogMapper.insert(blog);
    }

    /**
     * 修改Blog
     */
    public int update(Long id, String coverImages, String content, String sourceUrl) {
        Blog blog = new Blog();
        blog.setId(id);
        blog.setCoverImages(coverImages);
        blog.setContent(content);
        blog.setSourceUrl(sourceUrl);
        blog.setUpdateTime(System.currentTimeMillis() / 1000);
        return blogMapper.update(blog);
    }

    /**
     * 软删除
     */
    public int delete(Long id) {

        return blogMapper.delete(id, System.currentTimeMillis() / 1000);
    }

}

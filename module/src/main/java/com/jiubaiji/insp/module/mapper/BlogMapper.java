package com.jiubaiji.insp.module.mapper;

import com.jiubaiji.insp.module.entity.Blog;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BlogMapper {
  Blog getById(@Param("id") Long id);

  List<Blog> getAll();

  // ==========新增 分页+模糊查询==========
  List<Blog> getPageList(
      @Param("offset") int offset,
      @Param("pageSize") int pageSize,
      @Param("keyword") String keyword);

  // ==========新增 查询有效博客总条数（带模糊条件）==========
  Long getTotal(@Param("keyword") String keyword);

  int insert(@Param("blog") Blog blog);

  int update(@Param("blog") Blog blog);

  int delete(@Param("id") Long id, @Param("updateTime") Integer updateTime);
}

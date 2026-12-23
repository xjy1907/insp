package com.jiubaiji.insp.module.mapper;

import com.jiubaiji.insp.module.entity.Blog;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface BlogMapper {

  @Select("SELECT * FROM blog WHERE id = #{id} AND is_deleted = 0")
  Blog getById(@Param("id") Long id);

  @Select("SELECT * FROM blog WHERE is_deleted = 0")
  List<Blog> getAll();

  // ==========新增 管理后台分页查询==========
  @Select("SELECT * FROM blog WHERE is_deleted = 0 ORDER BY id LIMIT #{offset}, #{pageSize}")
  List<Blog> selectPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

  // ==========新增 查询有效博客总条数==========
  @Select("SELECT count(*) FROM blog WHERE is_deleted = 0")
  Long selectTotal();

  int insert(@Param("blog") Blog blog);

  int update(@Param("blog") Blog blog);

  @Update("UPDATE blog SET is_deleted = 1, update_time = #{updateTime} WHERE id = #{id}")
  int delete(@Param("id") Long id, @Param("updateTime") Integer updateTime);
}

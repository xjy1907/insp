package com.jiubaiji.insp.mapper;

import com.jiubaiji.insp.entity.Blog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface BlogMapper {

    @Select("SELECT * FROM blog WHERE id = #{id} AND is_deleted = 0")
    Blog getById(@Param("id") Long id);

    @Select("SELECT * FROM blog WHERE is_deleted = 0")
    List<Blog> getAll();


    int insert(@Param("blog") Blog blog);


    int update(@Param("blog") Blog blog);

    @Update("UPDATE blog SET is_deleted = 1, update_time = #{updateTime} WHERE id = #{id}")
    int delete(@Param("id") Long id, @Param("updateTime") Long updateTime);


}
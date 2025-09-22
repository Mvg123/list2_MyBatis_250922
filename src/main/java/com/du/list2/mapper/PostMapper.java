package com.du.list2.mapper;

import com.du.list2.model.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PostMapper {
    List<Post> findAll();
    Post findById(Long id);
    void insert(Post post);
    void update(Post post);
    void delete(Long id);
    List<Post> findPage(@Param("offset") int offset, @Param("limit") int limit);
    int count();
}

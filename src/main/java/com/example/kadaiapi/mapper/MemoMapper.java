package com.example.kadaiapi.mapper;

import com.example.kadaiapi.entity.Memo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemoMapper {

    @Select("SELECT * FROM memos WHERE user_id = #{userId} ORDER BY id")
    List<Memo> findByUserId(Long userId);

    @Select("SELECT * FROM memos WHERE id = #{id} AND user_id = #{userId}")
    Memo findByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    @Insert("INSERT INTO memos (user_id, title, content) VALUES (#{userId}, #{title}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Memo memo);

    @Update("UPDATE memos SET title = #{title}, content = #{content} WHERE id = #{id} AND user_id = #{userId}")
    int update(Memo memo);

    @Delete("DELETE FROM memos WHERE id = #{id} AND user_id = #{userId}")
    int delete(@Param("id") Long id, @Param("userId") Long userId);
}

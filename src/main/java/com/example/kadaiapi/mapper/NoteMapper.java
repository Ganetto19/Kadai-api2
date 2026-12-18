package com.example.kadaiapi.mapper;

import com.example.kadaiapi.dto.Note;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface NoteMapper {

    @Select("SELECT id, title, content, created_at FROM notes ORDER BY created_at DESC")
    List<Note> findAll();

    List<Note> findByUserId(Long userId);

    Note findByIdAndUserId(
            @Param("id") Long id,
            @Param("userId") Long userId
    );

    @Insert("INSERT INTO notes (title, content) VALUES (#{title}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Note note);

    int update(Note note);

    int delete(
            @Param("id") Long id,
            @Param("userId") Long userId
    );
}

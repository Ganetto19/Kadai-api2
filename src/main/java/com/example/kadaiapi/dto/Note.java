
package com.example.kadaiapi.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Note {
    private long id;
    private long userId;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}

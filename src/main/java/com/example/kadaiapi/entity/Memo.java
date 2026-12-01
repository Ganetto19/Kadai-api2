package com.example.kadaiapi.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Memo {
    private Long id;
    private Long userId;
    @NotBlank
    private String title;
    private String content;
}

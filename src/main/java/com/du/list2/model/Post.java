package com.du.list2.model;

import lombok.Data;

@Data
public class Post {
    private Long id;
    private String title;
    private String content;
    private String writer;
}

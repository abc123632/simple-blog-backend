package com.example.bokesingle.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
@TableName("articles")
public class Article {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String title;
    private String content;
    private String summary;

    @TableField("author_id") //
    private Long authorId;

    @TableField("author_name")
    private String authorName;

    @TableField("create_time") //
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;

    @TableField("status")
    private Integer status;

    @TableField("view_count")
    private Integer viewCount;


    @TableField("cover_image")
    private String coverImage;

    @TableField("tags")
    private String tags;

    @TableField("like_count")
    private Integer likeCount;

    @TableField("is_published")
    private Boolean isPublished;
}
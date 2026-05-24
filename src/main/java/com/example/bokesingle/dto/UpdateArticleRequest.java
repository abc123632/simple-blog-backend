package com.example.bokesingle.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "更新文章请求")
public class UpdateArticleRequest {

    @Schema(description = "文章标题", example = "我的博客文章")
    private String title;

    @Schema(description = "文章内容", example = "这是文章的正文内容...")
    private String content;

    @Schema(description = "文章摘要", example = "这是一篇关于...")
    private String summary;

    @Schema(description = "封面图片URL", example = "https://example.com/cover.jpg")
    private String coverImage;

    @Schema(description = "标签（逗号分隔）", example = "Java,Spring Boot,博客")
    private String tags;
}
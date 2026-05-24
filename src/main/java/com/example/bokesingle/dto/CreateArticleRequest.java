package com.example.bokesingle.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "创建文章请求")
public class CreateArticleRequest {

    @NotBlank(message = "标题不能为空")
    @Schema(description = "文章标题", example = "我的第一篇博客")
    private String title;

    @NotBlank(message = "内容不能为空")
    @Schema(description = "文章内容(Markdown)", example = "# Hello World\n这是内容...")
    private String content;

    @Schema(description = "文章摘要(可选，不传则自动截取)", example = "这是一篇测试文章")
    private String summary;

    @Schema(description = "封面图URL", example = "/uploads/cover.jpg")
    private String coverImage;

    @Schema(description = "标签(逗号分隔)", example = "Java,SpringBoot,博客")
    private String tags;
}

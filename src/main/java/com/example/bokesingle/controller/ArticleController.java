package com.example.bokesingle.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.bokesingle.config.JwtUtil;
import com.example.bokesingle.entity.Article;
import com.example.bokesingle.mapper.ArticleMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/articles")
@SecurityRequirement(name = "Bearer Authentication")
public class ArticleController {
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "发表文章", description = "需要 JWT 认证")
    @PostMapping
    public String createArticle(@RequestHeader("Authorization") String token,
                                @RequestParam String title,
                                @RequestParam String content) {
        Long userId = jwtUtil.getUserIdFromToken(token.replace("Bearer ", ""));
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setAuthorId(userId);
        articleMapper.insert(article);
        return "文章发布成功";
    }

    @GetMapping
    public IPage<Article> getArticles(@RequestParam(defaultValue = "1") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        return articleMapper.selectPage(new Page<>(page, size), null);
    }
}

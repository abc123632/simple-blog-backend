package com.example.bokesingle.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.bokesingle.config.JwtUtil;
import com.example.bokesingle.dto.CreateArticleRequest;
import com.example.bokesingle.dto.UpdateArticleRequest;
import com.example.bokesingle.entity.Article;
import com.example.bokesingle.entity.User;
import com.example.bokesingle.mapper.ArticleMapper;
import com.example.bokesingle.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@Tag(name = "文章管理")
@SecurityRequirement(name = "Bearer Authentication")
public class ArticleController {
    @Autowired
    private ArticleService articleService;
    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "获取所有已发布的文章")
    @GetMapping
    public List<Article> getArticles(@RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        return articleService.getPublishedArticles(page - 1, size);
    }

    @Operation(summary = "获取我的草稿")
    @GetMapping("/my-drafts")
    public List<Article> getMyDrafts(@RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        User currentUser = getCurrentUser();
        return articleService.getDraftsByAuthor(currentUser.getId(), page - 1, size);
    }

    @Operation(summary = "根据ID获取文章详情")
    @GetMapping("/{id}")
    public Article getArticle(@PathVariable Long id) {
        articleService.incrementViewCount(id);
        return articleService.getArticleById(id);
    }

    @Operation(summary = "创建文章草稿", description = "需要 JWT 认证，创建后默认未发布")
    @PostMapping
    public Article createArticle(@RequestBody Article article) {
        User currentUser = getCurrentUser();
        return articleService.createArticle(article, currentUser);
    }

    @Operation(summary = "发布文章", description = "将草稿文章发布为已发布状态")
    @PutMapping("/{id}/publish")
    public Article publishArticle(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        return articleService.publishArticle(id, currentUser);
    }

    @Operation(summary = "修改文章", description = "修改已发布的文章内容，只需填写要修改的字段")
    @PutMapping("/{id}")
    public Article updateArticle(@PathVariable Long id,
                                 @RequestBody UpdateArticleRequest request) {
        User currentUser = getCurrentUser();
        return articleService.updateArticle(id, request, currentUser);
    }

    @Operation(summary = "删除文章", description = "需要 JWT 认证")
    @DeleteMapping("/{id}")
    public void deleteArticle(@PathVariable Long id) {
        User currentUser = getCurrentUser();
        articleService.deleteArticle(id, currentUser);
    }

    private User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof User) {
            return (User) principal;
        }
        throw new RuntimeException("未认证用户");
    }
}

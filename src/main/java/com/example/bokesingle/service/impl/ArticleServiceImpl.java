package com.example.bokesingle.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.bokesingle.dto.UpdateArticleRequest;
import com.example.bokesingle.entity.Article;
import com.example.bokesingle.entity.User;
import com.example.bokesingle.mapper.ArticleMapper;
import com.example.bokesingle.service.ArticleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {
    @Override
    public List<Article> getPublishedArticles(int page, int size) {
        Page<Article> pageInfo = new Page<>(page, size);
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("is_published", true)
                .orderByDesc("create_time");
        return this.page(pageInfo, wrapper).getRecords();
    }

    @Override
    public List<Article> getArticlesByAuthor(Long authorId, int page, int size) {
        Page<Article> pageInfo = new Page<>(page, size);
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("author_id", authorId)
                .orderByDesc("create_time");
        return this.page(pageInfo, wrapper).getRecords();
    }

    @Override
    public List<Article> getDraftsByAuthor(Long authorId, int page, int size) {
        Page<Article> pageInfo = new Page<>(page, size);
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("author_id", authorId)
                .eq("is_published", false)
                .orderByDesc("create_time");
        return this.page(pageInfo, wrapper).getRecords();
    }

    @Override
    public Article getArticleById(Long id) {
        return this.getById(id);
    }

    @Override
    @Transactional
    public Article createArticle(Article article, User author) {
        article.setAuthorId(author.getId());
        article.setAuthorName(author.getUsername());
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        article.setStatus(0);
        article.setViewCount(0);
        article.setLikeCount(0);
        article.setIsPublished(false);

        save(article);
        return article;
    }

    @Override
    @Transactional
    public Article publishArticle(Long id, User currentUser) {
        Article article = this.getById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        if (!article.getAuthorId().equals(currentUser.getId())) {
            throw new RuntimeException("无权限发布此文章");
        }
        if (article.getIsPublished()) {
            throw new RuntimeException("文章已发布，无需重复发布");
        }

        article.setIsPublished(true);
        article.setUpdateTime(LocalDateTime.now());
        this.updateById(article);
        return article;
    }

    @Override
    @Transactional
    public Article updateArticle(Long id, Article article, User currentUser) {
        Article existing = this.getById(id);
        if (existing == null || !existing.getAuthorId().equals(currentUser.getId())) {
            throw new RuntimeException("文章不存在或无权限修改");
        }
        existing.setTitle(article.getTitle())
                .setContent(article.getContent())
                .setSummary(article.getSummary())
                .setCoverImage(article.getCoverImage())
                .setTags(article.getTags())
                .setUpdateTime(LocalDateTime.now());
        this.updateById(existing);
        return existing;
    }

    @Override
    @Transactional
    public void deleteArticle(Long id, User currentUser) {
        Article existing = this.getById(id);
        if (existing == null || !existing.getAuthorId().equals(currentUser.getId())) {
            throw new RuntimeException("文章不存在或无权限删除");
        }
        this.removeById(id);
    }

    @Override
    @Transactional
    public void incrementViewCount(Long id) {
        Article article = this.getById(id);
        if (article != null) {
            article.setViewCount(article.getViewCount() + 1);
            this.updateById(article);
        }
    }

    @Override
    @Transactional
    public Article updateArticle(Long id, UpdateArticleRequest request, User currentUser) {
        Article existing = this.getById(id);
        if (existing == null || !existing.getAuthorId().equals(currentUser.getId())) {
            throw new RuntimeException("文章不存在或无权限修改");
        }

        // 只更新提供的字段（非 null 的字段）
        if (request.getTitle() != null) {
            existing.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            existing.setContent(request.getContent());
        }
        if (request.getSummary() != null) {
            existing.setSummary(request.getSummary());
        }
        if (request.getCoverImage() != null) {
            existing.setCoverImage(request.getCoverImage());
        }
        if (request.getTags() != null) {
            existing.setTags(request.getTags());
        }

        existing.setUpdateTime(LocalDateTime.now());
        this.updateById(existing);
        return existing;
    }


}

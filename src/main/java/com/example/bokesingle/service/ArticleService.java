package com.example.bokesingle.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.bokesingle.dto.UpdateArticleRequest;
import com.example.bokesingle.entity.Article;
import com.example.bokesingle.entity.User;

import java.util.List;


public interface ArticleService extends IService<Article> {
    List<Article> getPublishedArticles(int page, int size);
    List<Article> getArticlesByAuthor(Long authorId, int page, int size);
    List<Article> getDraftsByAuthor(Long authorId, int page, int size);
    Article getArticleById(Long id);
    Article createArticle(Article article, User currentUser);
    Article publishArticle(Long id, User currentUser);
    Article updateArticle(Long id, Article article, User currentUser);
    void deleteArticle(Long id, User currentUser);
    void incrementViewCount(Long id);
    Article updateArticle(Long id, UpdateArticleRequest request, User currentUser);


}


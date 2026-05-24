// src/test/java/com/example/bokesingle/service/ArticleServiceTest.java
package com.example.bokesingle.service;

import com.example.bokesingle.entity.Article;
import com.example.bokesingle.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ArticleServiceTest {

    @Autowired
    private ArticleService articleService;

    @Test
    void testCreateArticle() {
        User user = new User();
        user.setId(1L);

        Article article = new Article();
        article.setTitle("Test Article");
        article.setContent("This is a test article content");

        Article savedArticle = articleService.createArticle(article, user);

        assertNotNull(savedArticle.getId());
        assertEquals("Test Article", savedArticle.getTitle());
        assertEquals(1L, savedArticle.getAuthorId());
    }
}
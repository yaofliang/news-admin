package com.example.news;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class News {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 160) private String title;
    @Column(nullable = false, length = 60) private String category;
    @Column(nullable = false, length = 80) private String author;
    @Column(nullable = false, length = 12000) private String content;
    @Column(nullable = false) private LocalDateTime createdAt;
    protected News() {}
    public News(String title, String category, String author, String content) { this.title=title; this.category=category; this.author=author; this.content=content; this.createdAt=LocalDateTime.now(); }
    public Long getId(){return id;} public String getTitle(){return title;} public String getCategory(){return category;} public String getAuthor(){return author;} public String getContent(){return content;} public LocalDateTime getCreatedAt(){return createdAt;}
    public void update(String title,String category,String author,String content){this.title=title;this.category=category;this.author=author;this.content=content;}
}

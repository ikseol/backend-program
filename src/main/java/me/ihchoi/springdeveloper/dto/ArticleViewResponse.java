package me.ihchoi.springdeveloper.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import me.ihchoi.springdeveloper.dao.Article;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ArticleViewResponse 가 생성될 때 정보 초기화를 진행할 생성자.
    // 아티클 객체를 받아서 getter 메소드로 초기화 진행
    public ArticleViewResponse(Article article) {
        this.id = (long) article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
        this.createdAt = article.getCreatedAt();
        this.updatedAt = article.getUpdatedAt();
    }
}

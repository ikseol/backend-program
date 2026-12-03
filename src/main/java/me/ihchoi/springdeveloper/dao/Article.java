package me.ihchoi.springdeveloper.dao;

import jakarta.persistence.*;
import lombok.*;
import me.ihchoi.springdeveloper.dto.ArticleUpdateRequest;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity // 엔티티 어노테이션
@Getter// private인 필드에 접근하기 위한 getter 메소드 자동 생성 lombok이 지원하는 기능
@NoArgsConstructor(access = AccessLevel.PROTECTED)
// 기본 생성자 자동 생성, 같은 패키지 내의 클래스에서만 생성하게 지정 = access = AccessLevel.PROTECTED

//@Table(name = "MyArticle") 이런식으로 하면 테이블 이름 임의 지정 가능

// 정보 은닉 -> 특별한 이유가 없으면 필드를 private로 지정. 객체 지향의 원칙 추상화 상속 정보은닉 캡슐화.

// 11-30
// 엔터티를 감시하는 역할을 함. 등록 날짜 자동 처리에 필요함.
@EntityListeners(AuditingEntityListener.class)
public class Article{
    @Id // 해당 필드가 PK임을 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 기본 키 자동 생성 + 증가 처리
    @Column(updatable = false) // 업데이트 방지
    private int id; // PK

    @Column(nullable = false)
    private String title; // Not Null

    @Column(nullable = false)
    private String content; // Not Null

    @CreatedDate // 객체가 생성된 시간이 자동으로 들어가는 어노테이션
    @Column(name="created_at")
    private LocalDateTime createdAt;
    // 게시글이 등록될 때 시간을 안 줘도 현재 시간이 자동으로 들어가게 처리하는 법.
    // 엔터티를 감시하는 역할을 함. 등록 날짜 자동 처리에 필요함.
    // 1. @EntityListeners(AuditingEntityListener.class) 어노테이션 +
    // 2. @CreatedDate 어노테이션 사용 +
    // 감시, 감사 : Auditing
    // 3. 프로젝트 전체에 대하여 Auditing 기능 키기 -> 스프링부트 시작하는 클래스에 @EnableJpaAuditing 을 추가.
    //  ㄴ 엔티티에 대한 감지를 하기 때문에 date.sql의 sql 실행은 감지 안 함.   -> 포스트맨 등으로 등록시에는 감지
    // 현재 DTO가 변경된 아티클 반영 불가능. -> 다음에는 DTO 수정 + html에 날짜 동적으로 표시

    @LastModifiedDate // 객체의 마지막 수정 일시를 자동으로 저장하는 어노테이션
    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @Builder
    public Article(String title, String content){
        this.title = title;
        this.content = content;
    }
    // 기존 : new Article(”A”,”B”)로 객체 생성 했는데
    // 빌더 : Article.builder().title(”A”).content(”B”) 이런 빌더 패턴을 가독성이 좋아서 현업에서 많이 적용.
    // → 빌더 어노테이션 사용하면 자동으로 생성 가능. 두 방법 모두 사용 가능

    // 11-12 crud의 u를 구현하기 위해 Update메소드를 추가.
    public void update(String title, String content){
        this.title = title;
        this.content = content;
    }
}


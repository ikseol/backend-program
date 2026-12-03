package me.ihchoi.springdeveloper.controller;


import lombok.RequiredArgsConstructor;
import me.ihchoi.springdeveloper.dao.Article;
import me.ihchoi.springdeveloper.dto.ArticleResponse;
import me.ihchoi.springdeveloper.dto.ArticleViewResponse;
import me.ihchoi.springdeveloper.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller  // 이 클래스가 컨트롤러라고 스프링부트에 명시, REST컨트롤러가 아닌 HTML을 응답으로 주는 일반 controller
@RequiredArgsConstructor // 필요한 인자를 가진 생성자 만드는 어노테이션 ( private final 이 붙은 맴버변수를 초기화 하기 위해 사용)
// AllArgs => 모든 맴버변수 초기화  noArgs = 기본 생성자 제작
public class BlogViewController {
    private final BlogService blogService; // 블로그 서비스 DI 받아야 함. 보통 @AutoWired로 받았음. // DI 다른 방법으로 받는법 : Final로 상수 선언 하고, AllArgsConstructor

    // api/articles 는 데이터    /articles 는 HTML
    @GetMapping("/articles")
    public String getArticles(Model model) {
        // 모델에 넣어줘야 할 정보는? -> 서비스에서 가져온 article 테이블에 있는 모든 레코드의 리스트

        // 모델에 넣어줄 데이터를 갖고 옴 (blogService 이용)
        List<Article> articles = blogService.findAll();
        // 컨트롤러가 HTML이나 최종 데이터를 만들 때는 엔터티를 그대로 사용하는것이 아니라 DTO를 사용해야한다.
        // 컨트롤러가 DTO로 반환 or 서비스에서 변환해서 제공
        // 전자로 실습 진행.
        // RestAPI에서 사용했던 DTO 말고 뷰를 위한 DTO를 따로 만들어서 변환.
        // DTO가 담아야 하는 것 : title, content, id (글 보러가기 구현)
        // 추후에 보러가기 눌렀을 때 작성자, 수정일시 등 상세정보도 추가 예정.

        // Article List를 ArticleViewList로 변환 -> stream 사용
        // 스트림과 맵을 이용해서 Article 객체를 ArticleViewList로 변환, 람다식 활용
//        List<ArticleViewResponse> result = articles.stream().map(item -> new ArticleViewResponse(item)).toList();
        List<ArticleViewResponse> result = articles.stream().map(ArticleViewResponse::new).toList();
        // stream으로 넘어오는 객체마다 .map(ArticleViewResponse::new) = new ArticleViewResponse(item)를 적용해라
        // ArticleViewResponse::new item이 암묵적으로 생략

        // 스트림 : 영단어 시냇물 ->
        // articles.stream -> 리스트의 원소 하나 하나를 시냇물따라 흘러가도록
        // stream().filter()걸러내기  .map() 바꾸기, 원소 하나하나마다 람다 실행

        // 모델에 가지고 온 데이터를 변환한 List<ArticleViewResponse> result를 넣어 줌.
        model.addAttribute("articles", result);

        // resources/templates/articleList.HTML 생성
        return "articleList";
    }

    // 글 상세보기를 구현하기 위해서 구현
    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model) {
        // id에 해당하는 블로그 글 가져오기
        Article article = blogService.findById(id);
        model.addAttribute("article", new ArticleViewResponse(article) );
        //                                        ArticleViewResponse 로 변환해서 model에 전달.

        return "articleView";
    }

    // 글 수정 요청 처리 + 글 등록할때도 동일하게 사용  == requestParam에 아이디가 없으면 새글등록, 있으면 수정요청
    @GetMapping("/new-article")
    public String newArticle(@RequestParam(required = false) Long id, Model model) {
    //                                required = false  -> RequestParam이 중복이여도 ok

        if (id == null) { // 새로운 블로그 글 등록 페이지 요청
            model.addAttribute("article", new ArticleViewResponse());
            // new ArticleResponse() 오류나는 이유 : 매개변수 없는 생성자가 없어서. -> NoArgsC... 추가
        } else { // 기존 글 변경
            Article article = blogService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article) );
        }

        return "newArticle";
    }
}

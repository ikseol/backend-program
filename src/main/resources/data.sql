-- 스프링 서버 실행시마다 실행될 SQL문
-- 글 등록을 미리 해줄 에정

INSERT INTO article(title, content, created_at, updated_at)
VALUES ('제목1', '내용1', now(), now());

INSERT INTO article(title, content, created_at, updated_at)
VALUES ('제목2', '내용2', now(), now());

INSERT INTO article(title, content, created_at, updated_at)
VALUES ('제목3', '내용3', now(), now());

INSERT INTO article(title, content, created_at, updated_at)
VALUES ('제목4', '내용4', now(), now());

INSERT INTO article(title, content, created_at, updated_at)
VALUES ('제목5', '내용5', now(), now());
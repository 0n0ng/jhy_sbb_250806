package com.ll.sbb;

import com.ll.sbb.article.Article;
import com.ll.sbb.article.ArticleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
class SbbApplicationTests {

	@Autowired
	private ArticleRepository articleRepository;

	@Test
	void jpatest01() {
		Article a1 = new Article();
		a1.setTitle("이건 게시글 제목");
		a1.setContent("이건 게시글 내용");
		a1.setCreateDate(LocalDateTime.now());
		this.articleRepository.save(a1);

		Article a2 = new Article();
		a2.setTitle("두 번째야");
		a2.setContent("두 번째 내용");
		a2.setCreateDate(LocalDateTime.now());
		this.articleRepository.save(a2);
	}

}

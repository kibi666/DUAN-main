package duan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import duan.model.Article;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    // Spring Data JPA tự động cung cấp các hàm findAll, findById, save,...
}
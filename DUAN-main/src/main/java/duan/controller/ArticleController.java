package duan.controller;

import duan.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import duan.model.Article;

@Controller
public class ArticleController {

    @Autowired
    private ArticleRepository articleRepository;

    // Trang chủ: Hiển thị danh sách tin tức
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("articles", articleRepository.findAll());
        return "index";
    }

    // Trang chi tiết bài viết
    @GetMapping("/article/{id}")
    public String articleDetail(@PathVariable Long id, Model model) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID bài viết không hợp lệ: " + id));
        model.addAttribute("article", article);
        return "detail";
    }

    // Hiển thị form thêm bài viết mới
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("article", new Article());
        return "create";
    }

    // Xử lý lưu bài viết mới vào DB
    @PostMapping("/create")
    public String saveArticle(@ModelAttribute Article article) {
        articleRepository.save(article);
        return "redirect:/";
    }
}
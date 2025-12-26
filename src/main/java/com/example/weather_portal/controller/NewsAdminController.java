package com.example.weather_portal.controller;

import com.example.weather_portal.model.News;
import com.example.weather_portal.repository.NewsRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequestMapping("/moderator/news")
public class NewsAdminController {

    @Autowired
    private NewsRepository newsRepository;

    @GetMapping
    public String listNews(Model model) {
        model.addAttribute("newsList", newsRepository.findAll());
        return "news-admin-list";
    }

    @GetMapping("/new")
    public String newNews(Model model) {
        model.addAttribute("news", new News());
        return "news-form";
    }

    @GetMapping("/edit/{id}")
    public String editNews(@PathVariable Long id, Model model) {
        News news = newsRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Новость не найдена"));
        model.addAttribute("news", news);
        return "news-form";
    }

    @PostMapping("/save")
    public String saveNews(@ModelAttribute News news) {
        newsRepository.save(news);
        return "redirect:/moderator/news";
    }

    @GetMapping("/delete/{id}")
    public String deleteNews(@PathVariable Long id) {
        newsRepository.deleteById(id);
        return "redirect:/moderator/news";
    }
}
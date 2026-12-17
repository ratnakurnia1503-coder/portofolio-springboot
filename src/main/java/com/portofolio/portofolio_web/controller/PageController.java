package com.portofolio.portofolio_web.controller;

import com.portofolio.portofolio_web.service.PortfolioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    private final PortfolioService portfolioService;

    public PageController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", portfolioService.getProfile());
        model.addAttribute("skills", portfolioService.getSkills());
        model.addAttribute("projects", portfolioService.getProjects());
        return "index";
    }
}
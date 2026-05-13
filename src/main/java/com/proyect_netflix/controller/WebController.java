package com.proyect_netflix.controller;


import com.proyect_netflix.DTO.RatingRequestDTO;
import com.proyect_netflix.sevice.RatingService;
import com.proyect_netflix.sevice.SeriesService;
import com.proyect_netflix.sevice.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/web")
@RequiredArgsConstructor
public class WebController {

    private final SeriesService seriesService;
    private final RatingService ratingService;
    private final UserService userService;

    @GetMapping("/catalog")
    public String catalog(Model model) {
        model.addAttribute("series", seriesService.getAll());
        return "catalog";
    }

    @GetMapping("/rate/{seriesId}")
    public String rateForm(@PathVariable Long seriesId, Model model) {
        model.addAttribute("series", seriesService.getById(seriesId));
        model.addAttribute("users", userService.getAll());
        return "rating";
    }

    @PostMapping("/rate")
    public String submitRating(
            @RequestParam Long userId,
            @RequestParam Long seriesId,
            @RequestParam Integer score,
            Model model) {
        try {
            RatingRequestDTO dto = new RatingRequestDTO();
            dto.setUserId(userId);
            dto.setSeriesId(seriesId);
            dto.setScore(score);
            ratingService.rate(dto);
            return "redirect:/web/dashboard";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("series", seriesService.getById(seriesId));
            model.addAttribute("users", userService.getAll());
            return "rating";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("stats", ratingService.getDashboard());
        return "dashboard";
    }
}
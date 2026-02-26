package com.cognizant.cohort.controller;

import com.cognizant.cohort.service.CohortService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final CohortService cohortService;

    // --- MANUAL CONSTRUCTOR (Fixes "blank final field" error) ---
    public DashboardController(CohortService cohortService) {
        this.cohortService = cohortService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping({"/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("cohorts", cohortService.getAllCohorts());
        model.addAttribute("activeTab", "dashboard");
        return "dashboard";
    }

    @GetMapping("/mentors")
    public String mentors(Model model) {
        model.addAttribute("mentors", cohortService.getAllMentors());
        model.addAttribute("activeTab", "mentors");
        return "mentors";
    }
}
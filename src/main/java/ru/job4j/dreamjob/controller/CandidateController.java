package ru.job4j.dreamjob.controller;

import jdk.jfr.Threshold;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.job4j.dreamjob.service.CandidateService;
import ru.job4j.dreamjob.service.SimpleCandidateService;
import java.util.Objects;

@Controller
@RequestMapping("/candidates") /* We are going to work with candidates using URI /vacancies/** */
public class CandidateController {

    //private final CandidateService candidateService = SimpleCandidateService.getInstance();
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("candidates", candidateService.findAll());
        return "candidates/list";
    }

    @GetMapping("/create")
    public String getCreationPage() {
        return "candidates/create";
    }
}

package com.telious3.Anil.controllers;

import com.telious3.Anil.repositories.BookIssueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ReportController {

    private final BookIssueRepository bookIssueRepository;

    @GetMapping("/report")
    public String showReport(Model model) {
        model.addAttribute("reportList", bookIssueRepository.fetchReport());
        return "report";
    }

}

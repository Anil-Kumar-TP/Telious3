package com.telious3.Anil.controllers;

import com.telious3.Anil.service.BookIssueService;
import com.telious3.Anil.service.BookService;
import com.telious3.Anil.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class BookIssueController {

    private final MemberService memberService;
    private final BookService bookService;
    private final BookIssueService bookIssueService;

    @GetMapping("/issue")
    public String loadIssuePage(
            @RequestParam(required = false) Long memberId,
            @RequestParam(required = false) Long bookId,
            Model model
    ) {

        model.addAttribute("members", memberService.getAllMembers());
        model.addAttribute("books", bookService.getAllBooks());

        if (memberId != null) {
            model.addAttribute("selectedMember",
                               memberService.getMemberById(memberId));
        }

        if (bookId != null) {
            model.addAttribute("selectedBook",
                               bookService.getBookById(bookId));
        }

        return "issueBook";
    }

    @PostMapping("/issue")
    public String issueBook(
            @RequestParam Long memberId,
            @RequestParam Long bookId,
            @RequestParam LocalDate issueDate,
            @RequestParam LocalDate returnDate
    ) {
        bookIssueService.issueBook(memberId, bookId, issueDate, returnDate);
        return "redirect:/report";
    }

}

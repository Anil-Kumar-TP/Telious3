package com.telious3.Anil.service.impl;

import com.telious3.Anil.entities.BookIssue;
import com.telious3.Anil.repositories.BookIssueRepository;
import com.telious3.Anil.repositories.BookRepository;
import com.telious3.Anil.repositories.MemberRepository;
import com.telious3.Anil.service.BookIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BookIssueServiceImpl implements BookIssueService{

    private final BookIssueRepository bookIssueRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;


    @Override
    public void issueBook(Long memberId, Long bookId, LocalDate issueDate, LocalDate returnDate) {
        BookIssue issue = new BookIssue();
        issue.setMember(memberRepository.findById(memberId).orElseThrow());
        issue.setBook(bookRepository.findById(bookId).orElseThrow());
        issue.setIssueDate(issueDate);
        issue.setReturnDate(returnDate);

        bookIssueRepository.save(issue);
    }
}
